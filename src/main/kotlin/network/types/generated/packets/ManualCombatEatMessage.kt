// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ManualCombatEatMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("PlayerId")
	val playerId: Short = 0,
	@JsonProperty("PlayerKey")
	val playerKey: Int = 0,
) : NetworkMessage()
