// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class DamageTakenAndCurrentHealth(
	@JsonProperty("DamageTaken")
	val damageTaken: Int = 0,
	@JsonProperty("CurrentHealth")
	val currentHealth: Short = 0,
	@JsonProperty("ConsumedFoodItemId")
	val consumedFoodItemId: Int = 0,
	@JsonProperty("FoodConsumedFromStorage")
	val foodConsumedFromStorage: Boolean = false,
	@JsonProperty("Dodged")
	val dodged: Boolean = false,
	@JsonProperty("Shielded")
	val shielded: Boolean = false,
)
