// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdItemAmount

data class WithdrawMultipleLeaverDepositItemsMessage(
	@JsonProperty("Items")
	val items: List<ItemIdItemAmount>? = null,
	@JsonProperty("ActorUsername")
	val actorUsername: String? = null,
	@JsonProperty("AmountsWithdrawn")
	val amountsWithdrawn: List<ItemIdItemAmount>? = null,
) : NetworkMessage()
