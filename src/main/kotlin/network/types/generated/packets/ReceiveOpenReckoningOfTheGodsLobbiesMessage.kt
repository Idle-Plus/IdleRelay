// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.OpenRaidLobby
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class ReceiveOpenReckoningOfTheGodsLobbiesMessage(
	@JsonProperty("Lobbies")
	val lobbies: List<OpenRaidLobby>? = null,
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("CountOnly")
	val countOnly: Boolean = false,
	@JsonProperty("Count")
	val count: Int = 0,
) : NetworkMessage()
