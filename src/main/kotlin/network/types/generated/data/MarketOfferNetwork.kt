// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.MarketOfferStatus

data class MarketOfferNetwork(
	@JsonProperty("Id")
	val id: String? = null,
	@JsonProperty("Status")
	val status: MarketOfferStatus = MarketOfferStatus.Active,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Price")
	val price: Int = 0,
	@JsonProperty("OriginalFullAmount")
	val originalFullAmount: Int = 0,
	@JsonProperty("AmountLeft")
	val amountLeft: Int = 0,
	@JsonProperty("TotalPurchasedItems")
	val totalPurchasedItems: Int = 0,
	@JsonProperty("ClaimableItems")
	val claimableItems: Int = 0,
	@JsonProperty("ReimbursedGold")
	val reimbursedGold: Int = 0,
	@JsonProperty("AllGoldProcessedInTrade")
	val allGoldProcessedInTrade: Int = 0,
)
