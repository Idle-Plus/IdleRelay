// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.CombatTeamPlayer

data class TowerRunStartedMessage(
	@JsonProperty("RunId")
	val runId: String? = null,
	@JsonProperty("StartFloor")
	val startFloor: Int = 0,
	@JsonProperty("EngageBosses")
	val engageBosses: Boolean = false,
	@JsonProperty("RepeatBracket")
	val repeatBracket: Boolean = false,
	@JsonProperty("RepeatFloor")
	val repeatFloor: Boolean = false,
	@JsonProperty("LocalMemberKey")
	val localMemberKey: Int = 0,
	@JsonProperty("EatPercentage")
	val eatPercentage: Int = 0,
	@JsonProperty("UsingPickyEater")
	val usingPickyEater: Boolean = false,
	@JsonProperty("TeamMemberStats")
	val teamMemberStats: List<CombatTeamPlayer>? = null,
) : NetworkMessage()
