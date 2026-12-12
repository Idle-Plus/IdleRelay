package dev.uraxys.idleclient.utils.utils

import com.fasterxml.jackson.annotation.JsonInclude
import tools.jackson.core.JsonParser
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.cfg.DateTimeFeature
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import tools.jackson.module.kotlin.kotlinModule
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset

object Common {

	/**
	 * Used when parsing messages from the server.
	 */
	val RELAY_INBOUND_NETWORK_JSON: ObjectMapper = mapperBuilder()
		.changeDefaultPropertyInclusion { it.withValueInclusion(JsonInclude.Include.NON_DEFAULT) }
		.addModule(SimpleModule().addDeserializer(Instant::class.java, FlexibleInstantDeserializer()))
		.addModule(NetworkEnumModule())
		.build()

	/**
	 * Used when sending messages to the client.
	 */
	val RELAY_OUTBOUND_NETWORK_JSON: ObjectMapper = mapperBuilder()
		.addModule(NetworkEnumModule())
		.build()

	/**
	 * General use object mapper.
	 */
	val JSON: ObjectMapper = mapperBuilder()
		.addModule(NetworkEnumModule())
		.build()

	private fun mapperBuilder(): JsonMapper.Builder = JsonMapper.builderWithJackson2Defaults()
		.addModule(kotlinModule())
		.disable(DateTimeFeature.WRITE_DATES_AS_TIMESTAMPS)

}

class FlexibleInstantDeserializer : ValueDeserializer<Instant>() {
	override fun deserialize(
		p: JsonParser,
		ctxt: DeserializationContext
	): Instant? {
		val text = p.string.trim()

		if (text.endsWith("Z") || text.contains("+") || text.matches(Regex(".*-\\d{2}:?\\d{2}$"))) {
			return Instant.parse(text)
		}

		return LocalDateTime.parse(text)
			.toInstant(ZoneOffset.UTC)
	}
}
