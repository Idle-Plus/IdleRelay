// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiveBlockedPlayersMessage(
	@JsonProperty("BlockedPlayers")
	val blockedPlayers: List<String>? = null,
	@JsonProperty("BlockedDisplayNames")
	val blockedDisplayNames: List<String>? = null,
) : NetworkMessage()
