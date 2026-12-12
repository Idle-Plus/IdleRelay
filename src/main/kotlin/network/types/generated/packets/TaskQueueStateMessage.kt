// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TaskQueueState

data class TaskQueueStateMessage(
	@JsonProperty("State")
	val state: TaskQueueState? = null,
	@JsonProperty("Notice")
	val notice: Short = 0,
	@JsonProperty("NoticeTaskType")
	val noticeTaskType: Int = 0,
	@JsonProperty("NoticeTaskId")
	val noticeTaskId: Int = 0,
	@JsonProperty("NoticeReason")
	val noticeReason: Short = 0,
	@JsonProperty("SkippedSteps")
	val skippedSteps: Int = 0,
	@JsonProperty("QueueFinished")
	val queueFinished: Boolean = false,
	@JsonProperty("AddedSteps")
	val addedSteps: Int = 0,
) : NetworkMessage()
