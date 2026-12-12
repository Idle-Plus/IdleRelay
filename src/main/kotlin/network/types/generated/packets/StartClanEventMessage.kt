// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkMinigamePlayer
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventType
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class StartClanEventMessage(
	@JsonProperty("ParticipatingPlayers")
	val participatingPlayers: List<NetworkMinigamePlayer>? = null,
	@JsonProperty("EventType")
	val eventType: ClanEventType = ClanEventType.None,
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("AutoRun")
	val autoRun: Boolean = false,
) : NetworkMessage()
