// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PurchaseShopItemMessage(
	@JsonProperty("ItemShopId")
	val itemShopId: Int = 0,
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("ItemsToAdd")
	val itemsToAdd: Map<Int, Int>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
) : NetworkMessage()
