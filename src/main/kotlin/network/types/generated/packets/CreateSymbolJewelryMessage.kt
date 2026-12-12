// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class CreateSymbolJewelryMessage(
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("ChosenJewelryItemId")
	val chosenJewelryItemId: Int = 0,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
	@JsonProperty("ItemsToAdd")
	val itemsToAdd: Map<Int, Int>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
) : NetworkMessage()
