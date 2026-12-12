// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ClanBuffGainSummary(
	@JsonProperty("Experience")
	val experience: Map<Skill, Double>? = null,
	@JsonProperty("Items")
	val items: Map<Int, Long>? = null,
	@JsonProperty("BonusPercentages")
	val bonusPercentages: List<Int>? = null,
	@JsonProperty("Points")
	val points: Long = 0,
	@JsonProperty("Procs")
	val procs: Long = 0,
	@JsonProperty("Credits")
	val credits: Long = 0,
	@JsonProperty("Health")
	val health: Long = 0,
	@JsonProperty("PotionSeconds")
	val potionSeconds: Long = 0,
	@JsonProperty("IsEmpty")
	val isEmpty: Boolean = false,
)
