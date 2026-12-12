// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanHistoryEntry
import java.time.Instant

data class GroupIronmanClanPlayerStateMessage(
	@JsonProperty("History")
	val history: List<ClanHistoryEntry>? = null,
	@JsonProperty("TimeUntilCanLeaveCurrentClan")
	val timeUntilCanLeaveCurrentClan: Instant? = null,
	@JsonProperty("CooldownIfLeaveClan")
	val cooldownIfLeaveClan: Instant? = null,
	@JsonProperty("LeaveCooldownUntil")
	val leaveCooldownUntil: Instant? = null,
) : NetworkMessage()
