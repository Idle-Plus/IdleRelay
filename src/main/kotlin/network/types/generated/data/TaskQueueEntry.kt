// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType
import dev.uraxys.idleclient.network.types.generated.enums.QuestType
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class TaskQueueEntry(
	@JsonProperty("Id")
	val id: Int = 0,
	@JsonProperty("TaskType")
	val taskType: TaskType = TaskType.None,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("Goal")
	val goal: Int = 0,
	@JsonProperty("Progress")
	val progress: Int = 0,
	@JsonProperty("TargetLevel")
	val targetLevel: Int = 0,
	@JsonProperty("Quest")
	val quest: QuestType = QuestType.None,
	@JsonProperty("QuestPeriod")
	val questPeriod: QuestPeriodType = QuestPeriodType.None,
)
