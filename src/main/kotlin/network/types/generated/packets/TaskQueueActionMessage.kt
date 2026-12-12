// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class TaskQueueActionMessage(
	@JsonProperty("Action")
	val action: Short = 0,
	@JsonProperty("EntryId")
	val entryId: Int = 0,
	@JsonProperty("TaskType")
	val taskType: Int = 0,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("Goal")
	val goal: Int = 0,
	@JsonProperty("Index")
	val index: Int = 0,
	@JsonProperty("ClearFirst")
	val clearFirst: Boolean = false,
) : NetworkMessage()
