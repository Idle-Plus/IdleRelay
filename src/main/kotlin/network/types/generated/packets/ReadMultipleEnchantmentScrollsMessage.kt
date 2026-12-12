// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ReadMultipleEnchantmentScrollsMessage(
	@JsonProperty("ScrollItemId")
	val scrollItemId: Int = 0,
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
) : NetworkMessage()
