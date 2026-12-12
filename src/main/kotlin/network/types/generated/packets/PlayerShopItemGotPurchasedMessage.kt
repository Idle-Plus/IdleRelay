// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerShopItemGotPurchasedMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("Slot")
	val slot: Short = 0,
	@JsonProperty("Price")
	val price: Int = 0,
	@JsonProperty("PurchasingPlayerName")
	val purchasingPlayerName: String? = null,
) : NetworkMessage()
