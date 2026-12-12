// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class RaidPlayerGotHit(
	@JsonProperty("Damage")
	val damage: Int = 0,
	@JsonProperty("FoodIdConsumed")
	val foodIdConsumed: Int = 0,
	@JsonProperty("Shielded")
	val shielded: Boolean = false,
	@JsonProperty("LethalHitNegated")
	val lethalHitNegated: Boolean = false,
)
