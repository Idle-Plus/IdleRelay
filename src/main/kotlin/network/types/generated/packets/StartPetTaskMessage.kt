// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class StartPetTaskMessage(
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
) : NetworkMessage()
