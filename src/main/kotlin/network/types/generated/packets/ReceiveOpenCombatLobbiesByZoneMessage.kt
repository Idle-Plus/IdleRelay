// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.OpenCombatLobby

data class ReceiveOpenCombatLobbiesByZoneMessage(
	@JsonProperty("Lobbies")
	val lobbies: List<OpenCombatLobby>? = null,
	@JsonProperty("ZoneId")
	val zoneId: Short = 0,
	@JsonProperty("CountOnly")
	val countOnly: Boolean = false,
	@JsonProperty("Count")
	val count: Int = 0,
	@JsonProperty("CountsByTaskId")
	val countsByTaskId: Map<Int, Int>? = null,
) : NetworkMessage()
