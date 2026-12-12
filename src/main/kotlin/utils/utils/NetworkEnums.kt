package dev.uraxys.idleclient.utils.utils

import tools.jackson.core.JsonGenerator
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.JavaType
import tools.jackson.databind.KeyDeserializer
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.deser.KeyDeserializers
import tools.jackson.databind.deser.ValueDeserializerModifier
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.ser.std.StdSerializer
import dev.uraxys.idleclient.network.types.NetworkEnum

/**
 * Handles [NetworkEnum]s by value instead of position. Values are written as numbers and read from numbers or
 * names. Missing or null values give the constant with value 0. Map keys are written as names and read from names
 * or numbers.
 */
class NetworkEnumModule : SimpleModule() {

	init {
		addSerializer(NetworkEnum::class.java, NetworkEnumSerializer())
		setDeserializerModifier(object : ValueDeserializerModifier() {
			override fun modifyEnumDeserializer(
				config: DeserializationConfig,
				type: JavaType,
				beanDesc: BeanDescription.Supplier,
				deserializer: ValueDeserializer<*>
			): ValueDeserializer<*> {
				if (!NetworkEnum::class.java.isAssignableFrom(type.rawClass)) return deserializer
				return NetworkEnumDeserializer(NetworkEnumLookup(type.rawClass))
			}
		})
	}

	override fun setupModule(context: SetupContext) {
		super.setupModule(context)
		context.addKeyDeserializers(KeyDeserializers { type, _, _ ->
			if (!NetworkEnum::class.java.isAssignableFrom(type.rawClass)) null
			else NetworkEnumKeyDeserializer(NetworkEnumLookup(type.rawClass))
		})
	}
}

private class NetworkEnumLookup(val enumClass: Class<*>) {

	private val constants = this.enumClass.enumConstants.map { it as NetworkEnum }
	private val byValue = this.constants.asReversed().associateBy { it.value }
	private val byName = this.constants.associateBy { (it as Enum<*>).name }

	val default: NetworkEnum? = this.byValue[0L]

	fun byValue(value: Long): NetworkEnum? = this.byValue[value]
	fun byName(name: String): NetworkEnum? = this.byName[name]
}

private class NetworkEnumSerializer : StdSerializer<NetworkEnum>(NetworkEnum::class.java) {
	override fun serialize(value: NetworkEnum, gen: JsonGenerator, context: SerializationContext) {
		gen.writeNumber(value.value)
	}
}

private class NetworkEnumDeserializer(
	private val lookup: NetworkEnumLookup
) : StdDeserializer<NetworkEnum>(lookup.enumClass) {

	override fun deserialize(p: JsonParser, ctxt: DeserializationContext): NetworkEnum {
		val value = when (p.currentToken()) {
			JsonToken.VALUE_NUMBER_INT -> this.lookup.byValue(p.longValue)
			JsonToken.VALUE_STRING -> this.lookup.byName(p.string)
			else -> null
		}

		return value ?: ctxt.reportInputMismatch(this.lookup.enumClass,
			"Unknown enum value '${p.string}' for enum ${this.lookup.enumClass.canonicalName}.")
	}

	override fun getNullValue(ctxt: DeserializationContext): NetworkEnum? = this.lookup.default
	override fun getAbsentValue(ctxt: DeserializationContext): Any? = this.lookup.default
}

private class NetworkEnumKeyDeserializer(
	private val lookup: NetworkEnumLookup
) : KeyDeserializer() {

	override fun deserializeKey(key: String, ctxt: DeserializationContext): Any {
		return this.lookup.byName(key)
			?: key.toLongOrNull()?.let { this.lookup.byValue(it) }
			?: ctxt.reportInputMismatch(this.lookup.enumClass,
				"Unknown enum key '$key' for enum ${this.lookup.enumClass.canonicalName}.")
	}
}
