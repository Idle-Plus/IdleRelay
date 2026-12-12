// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.PlayerRewardType

data class ClaimRewardMessage(
	@JsonProperty("Type")
	val type: PlayerRewardType = PlayerRewardType.None,
	@JsonProperty("Amount")
	val amount: Int = 0,
) : NetworkMessage()
