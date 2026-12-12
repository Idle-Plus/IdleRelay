// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ExterminatingAssignmentProgressedMessage(
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("KillsAcquired")
	val killsAcquired: Int = 0,
	@JsonProperty("KillsRequired")
	val killsRequired: Int = 0,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
