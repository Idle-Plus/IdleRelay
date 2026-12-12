// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.TowerRunEndReason

data class TowerRunEndedMessage(
	@JsonProperty("Reason")
	val reason: TowerRunEndReason = TowerRunEndReason.None,
	@JsonProperty("LastFloorCleared")
	val lastFloorCleared: Int = 0,
	@JsonProperty("FloorsCleared")
	val floorsCleared: Int = 0,
) : NetworkMessage()
