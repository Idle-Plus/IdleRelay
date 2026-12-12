// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class HolidayHuntTaskInfo(
	@JsonProperty("TaskType")
	val taskType: TaskType = TaskType.None,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
)
