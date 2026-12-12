// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class TowerLobbySelectionMessage(
	@JsonProperty("StartFloor")
	val startFloor: Int = 0,
	@JsonProperty("EngageBosses")
	val engageBosses: Boolean = false,
	@JsonProperty("RepeatBracket")
	val repeatBracket: Boolean = false,
	@JsonProperty("RepeatFloor")
	val repeatFloor: Boolean = false,
) : NetworkMessage()
