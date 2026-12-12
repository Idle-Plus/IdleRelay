// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdWithCost

data class OpenItemResultMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemRewards")
	val itemRewards: Map<Int, Int>? = null,
	@JsonProperty("RefundAmount")
	val refundAmount: Int = 0,
	@JsonProperty("Steps")
	val steps: List<ItemIdWithCost>? = null,
) : NetworkMessage()
