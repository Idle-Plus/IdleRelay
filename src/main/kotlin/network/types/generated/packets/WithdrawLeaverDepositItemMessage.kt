// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class WithdrawLeaverDepositItemMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("ActorUsername")
	val actorUsername: String? = null,
	@JsonProperty("AmountWithdrawn")
	val amountWithdrawn: Int = 0,
) : NetworkMessage()
