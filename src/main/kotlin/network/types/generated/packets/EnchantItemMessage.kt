// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class EnchantItemMessage(
	@JsonProperty("ScrollItemId")
	val scrollItemId: Int = 0,
	@JsonProperty("TargetItemId")
	val targetItemId: Int = 0,
	@JsonProperty("TargetItemInInventory")
	val targetItemInInventory: Boolean = false,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
	@JsonProperty("ItemsToAdd")
	val itemsToAdd: Map<Int, Int>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
) : NetworkMessage()
