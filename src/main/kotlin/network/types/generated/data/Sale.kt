// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.SalePlatform
import java.time.Instant

data class Sale(
	@JsonProperty("Id")
	val id: String? = null,
	@JsonProperty("DisplayNameKey")
	val displayNameKey: String? = null,
	@JsonProperty("TitleTranslations")
	val titleTranslations: Map<String, String>? = null,
	@JsonProperty("StartTimeUtc")
	val startTimeUtc: Instant? = null,
	@JsonProperty("EndTimeUtc")
	val endTimeUtc: Instant? = null,
	@JsonProperty("Platforms")
	val platforms: List<SalePlatform>? = null,
	@JsonProperty("ProductIds")
	val productIds: List<String>? = null,
	@JsonProperty("DiscountPercent")
	val discountPercent: Int = 0,
	@JsonProperty("PublisherPlanId")
	val publisherPlanId: String? = null,
	@JsonProperty("MobilePriceChecks")
	val mobilePriceChecks: List<MobileSalePriceCheck>? = null,
	@JsonProperty("PriceRestoration")
	val priceRestoration: Boolean = false,
)
