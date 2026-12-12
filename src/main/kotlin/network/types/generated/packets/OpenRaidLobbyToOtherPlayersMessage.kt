// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class OpenRaidLobbyToOtherPlayersMessage(
	@JsonProperty("Closed")
	val closed: Boolean = false,
	@JsonProperty("FriendsAndClanOnly")
	val friendsAndClanOnly: Boolean = false,
	@JsonProperty("AutoAccept")
	val autoAccept: Boolean = false,
	@JsonProperty("Refresh")
	val refresh: Boolean = false,
) : NetworkMessage()
