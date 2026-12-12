// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PurchasePlayerShopItemResponseMessage(
	@JsonProperty("Success")
	val success: Boolean = false,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("Price")
	val price: Int = 0,
	@JsonProperty("ShopOwnerName")
	val shopOwnerName: String? = null,
) : NetworkMessage()
