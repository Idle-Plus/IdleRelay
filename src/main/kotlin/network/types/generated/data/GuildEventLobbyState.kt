// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventType

data class GuildEventLobbyState(
	@JsonProperty("EventType")
	val eventType: ClanEventType = ClanEventType.None,
	@JsonProperty("EventIsCurrentlyRunning")
	val eventIsCurrentlyRunning: Boolean = false,
	@JsonProperty("MembersInParty")
	val membersInParty: Short = 0,
)
