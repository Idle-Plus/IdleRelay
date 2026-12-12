// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType

data class DebugSetPvmStatMessage(
	@JsonProperty("StatType")
	val statType: PvmStatType = PvmStatType.None,
	@JsonProperty("Value")
	val value: Int = 0,
	@JsonProperty("IsPlayer")
	val isPlayer: Boolean = false,
) : NetworkMessage()
