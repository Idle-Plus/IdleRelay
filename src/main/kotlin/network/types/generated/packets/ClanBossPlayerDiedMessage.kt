// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ClanBossPlayerDiedMessage(
	@JsonProperty("PlayersKilledById")
	val playersKilledById: String? = null,
	@JsonProperty("IsEveryoneDead")
	val isEveryoneDead: Boolean = false,
) : NetworkMessage()
