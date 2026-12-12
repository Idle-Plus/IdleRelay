// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.MarketOfferNetwork

data class PlayerMarketOrdersMessage(
	@JsonProperty("SellOffers")
	val sellOffers: List<MarketOfferNetwork>? = null,
	@JsonProperty("BuyOffers")
	val buyOffers: List<MarketOfferNetwork>? = null,
) : NetworkMessage()
