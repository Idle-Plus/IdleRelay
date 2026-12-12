// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class RaidPlayerCompletedTasWithCostsMessage(
	@JsonProperty("TaskType")
	val taskType: TaskType = TaskType.None,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("AmountToGive")
	val amountToGive: Short = 0,
	@JsonProperty("AmountToTake")
	val amountToTake: Short = 0,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
