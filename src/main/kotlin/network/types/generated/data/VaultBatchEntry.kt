// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal

data class VaultBatchEntry(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Tier")
	val tier: Int = 0,
	@JsonProperty("Amount")
	val amount: BigDecimal = BigDecimal.ZERO,
)
