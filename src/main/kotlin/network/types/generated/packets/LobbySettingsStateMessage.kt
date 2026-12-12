// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class LobbySettingsStateMessage(
	@JsonProperty("IsRaidLobby")
	val isRaidLobby: Boolean = false,
	@JsonProperty("IsOpen")
	val isOpen: Boolean = false,
	@JsonProperty("FriendsAndClanOnly")
	val friendsAndClanOnly: Boolean = false,
	@JsonProperty("AutoAccept")
	val autoAccept: Boolean = false,
	@JsonProperty("LeaderUsername")
	val leaderUsername: String? = null,
) : NetworkMessage()
