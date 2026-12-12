// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.PlayerRewardType

data class ClaimRewardResponseMessage(
	@JsonProperty("Type")
	val type: PlayerRewardType = PlayerRewardType.None,
	@JsonProperty("RollsUsed")
	val rollsUsed: Int = 0,
	@JsonProperty("Loot")
	val loot: Map<Int, Int>? = null,
) : NetworkMessage()
