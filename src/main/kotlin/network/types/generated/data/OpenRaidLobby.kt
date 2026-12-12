// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class OpenRaidLobby(
	@JsonProperty("LeaderUsername")
	val leaderUsername: String? = null,
	@JsonProperty("LeaderDisplayName")
	val leaderDisplayName: String? = null,
	@JsonProperty("Members")
	val members: Short = 0,
	@JsonProperty("LastBroadcastMinutesAgo")
	val lastBroadcastMinutesAgo: Short = 0,
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("InRaid")
	val inRaid: Boolean = false,
	@JsonProperty("FriendsAndClanOnly")
	val friendsAndClanOnly: Boolean = false,
	@JsonProperty("MaxMembers")
	val maxMembers: Short = 0,
	@JsonProperty("AutoAccept")
	val autoAccept: Boolean = false,
	@JsonProperty("SecondsSinceCreated")
	val secondsSinceCreated: Int = 0,
	@JsonProperty("Roster")
	val roster: List<OpenLobbyMember>? = null,
)
