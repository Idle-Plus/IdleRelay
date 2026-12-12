// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.StorageType

data class PetCompletedTaskMessage(
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("ItemRewards")
	val itemRewards: Map<Int, Int>? = null,
	@JsonProperty("ItemCosts")
	val itemCosts: Map<Int, Int>? = null,
	@JsonProperty("CostStorageType")
	val costStorageType: StorageType = StorageType.None,
	@JsonProperty("StopTask")
	val stopTask: Boolean = false,
	@JsonProperty("TaskFailed")
	val taskFailed: Boolean = false,
	@JsonProperty("PetExperience")
	val petExperience: Float = 0f,
	@JsonProperty("PlayerExperience")
	val playerExperience: Float = 0f,
) : NetworkMessage()
