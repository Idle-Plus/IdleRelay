// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class TaskStartedMessage(
	@JsonProperty("TaskType")
	val taskType: Int = 0,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("ElapsedMs")
	val elapsedMs: Int = 0,
) : NetworkMessage()
