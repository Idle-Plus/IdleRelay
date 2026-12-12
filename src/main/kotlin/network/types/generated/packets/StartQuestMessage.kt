// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class StartQuestMessage(
	@JsonProperty("TaskType")
	val taskType: Int = 0,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("QuestActionIndex")
	val questActionIndex: Short = 0,
) : NetworkMessage()
