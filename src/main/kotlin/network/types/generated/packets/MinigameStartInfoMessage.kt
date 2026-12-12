// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class MinigameStartInfoMessage(
	@JsonProperty("NextMinigameStartTimeTicks")
	val nextMinigameStartTimeTicks: Long = 0,
	@JsonProperty("NextMinigameType")
	val nextMinigameType: Skill = Skill.None,
) : NetworkMessage()
