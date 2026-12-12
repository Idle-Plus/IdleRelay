// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class UpgradeWeaponMessage(
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("SelectedWeaponItemId")
	val selectedWeaponItemId: Int = 0,
	@JsonProperty("ItemsToAdd")
	val itemsToAdd: Map<Int, Int>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
