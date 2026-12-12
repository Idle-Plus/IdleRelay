// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkMinigamePlayer

data class ResponseMinigameStateMessage(
	@JsonProperty("PlayerStates")
	val playerStates: List<NetworkMinigamePlayer>? = null,
	@JsonProperty("MsSinceLocalPlayerPreviousAttack")
	val msSinceLocalPlayerPreviousAttack: Double = 0.0,
	@JsonProperty("AutoRun")
	val autoRun: Boolean = false,
) : NetworkMessage()
