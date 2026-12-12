// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class OpenCombatLobby(
	@JsonProperty("LeaderUsername")
	val leaderUsername: String? = null,
	@JsonProperty("LeaderDisplayName")
	val leaderDisplayName: String? = null,
	@JsonProperty("Members")
	val members: Short = 0,
	@JsonProperty("LastBroadcastMinutesAgo")
	val lastBroadcastMinutesAgo: Short = 0,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("InCombat")
	val inCombat: Boolean = false,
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
