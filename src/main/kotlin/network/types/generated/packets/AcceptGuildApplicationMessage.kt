// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class AcceptGuildApplicationMessage(
	@JsonProperty("PlayerName")
	val playerName: String? = null,
	@JsonProperty("AcknowledgePrestigeBreak")
	val acknowledgePrestigeBreak: Boolean = false,
) : NetworkMessage()
