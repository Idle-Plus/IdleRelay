// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal

data class VaultMoveBatchEntry(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("FromTier")
	val fromTier: Int = 0,
	@JsonProperty("ToTier")
	val toTier: Int = 0,
	@JsonProperty("Amount")
	val amount: BigDecimal = BigDecimal.ZERO,
)
