// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerMarketItemBuyLimitStatus(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("BoughtAmount")
	val boughtAmount: Int = 0,
	@JsonProperty("TimeUntilReset")
	val timeUntilReset: String? = null,
) : NetworkMessage()
