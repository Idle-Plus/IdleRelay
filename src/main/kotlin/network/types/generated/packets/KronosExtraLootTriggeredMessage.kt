// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class KronosExtraLootTriggeredMessage(
	@JsonProperty("MemberIndexReceivingLoot")
	val memberIndexReceivingLoot: Short = 0,
	@JsonProperty("MemberKeyReceivingLoot")
	val memberKeyReceivingLoot: Int = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("Bagged")
	val bagged: Boolean? = null,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
