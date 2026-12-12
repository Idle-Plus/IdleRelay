// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.InAppPurchaseItem

data class ClanProductPurchasedMessage(
	@JsonProperty("PlayerName")
	val playerName: String? = null,
	@JsonProperty("IAPItem")
	val iapItem: InAppPurchaseItem = InAppPurchaseItem.None,
	@JsonProperty("Amount")
	val amount: Int = 0,
) : NetworkMessage()
