// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class EnemyAttackInfo(
	@JsonProperty("PlayerIndex")
	val playerIndex: Short = 0,
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("Damage")
	val damage: Int = 0,
	@JsonProperty("ConsumedFoodItemId")
	val consumedFoodItemId: Int = 0,
	@JsonProperty("HealAmount")
	val healAmount: Int = 0,
	@JsonProperty("Volley")
	val volley: Boolean = false,
	@JsonProperty("Shielded")
	val shielded: Boolean = false,
	@JsonProperty("LethalHitNegated")
	val lethalHitNegated: Boolean = false,
)
