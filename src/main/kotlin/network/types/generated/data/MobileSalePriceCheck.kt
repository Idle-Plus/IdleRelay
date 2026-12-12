// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.SalePlatform
import java.math.BigDecimal

data class MobileSalePriceCheck(
	@JsonProperty("Platform")
	val platform: SalePlatform = SalePlatform.None,
	@JsonProperty("ProductId")
	val productId: String? = null,
	@JsonProperty("Currency")
	val currency: String? = null,
	@JsonProperty("SalePrice")
	val salePrice: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("OriginalPrice")
	val originalPrice: BigDecimal = BigDecimal.ZERO,
)
