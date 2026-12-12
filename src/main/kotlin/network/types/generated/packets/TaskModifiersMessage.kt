// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TaskModifier

data class TaskModifiersMessage(
	@JsonProperty("tt")
	val taskType: Int = 0,
	@JsonProperty("ti")
	val taskId: Int = 0,
	@JsonProperty("ms")
	val actionTimeMs: Int = 0,
	@JsonProperty("x")
	val experience: Float = 0f,
	@JsonProperty("m")
	val modifiers: List<TaskModifier>? = null,
) : NetworkMessage()
