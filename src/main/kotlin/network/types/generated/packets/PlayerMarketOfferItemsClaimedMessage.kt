// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.MarketOfferNetwork

data class PlayerMarketOfferItemsClaimedMessage(
	@JsonProperty("MarketOffer")
	val marketOffer: MarketOfferNetwork? = null,
	@JsonProperty("IsBuyOffer")
	val isBuyOffer: Boolean = false,
) : NetworkMessage()
