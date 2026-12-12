// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PurchasePlayerShopItemMessage(
	@JsonProperty("ShopOwnerName")
	val shopOwnerName: String? = null,
	@JsonProperty("Slot")
	val slot: Short = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemPrice")
	val itemPrice: Int = 0,
) : NetworkMessage()
