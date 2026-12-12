// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal

data class OfflineProgressAuthoritativeState(
	@JsonProperty("InventoryJson")
	val inventoryJson: String? = null,
	@JsonProperty("Gold")
	val gold: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("EquippedAmmunitionAmount")
	val equippedAmmunitionAmount: Int = 0,
	@JsonProperty("SomeLootDidNotFit")
	val someLootDidNotFit: Boolean = false,
)
