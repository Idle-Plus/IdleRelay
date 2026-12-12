// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class RaidEnemyThreat(
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("Volley")
	val volley: Boolean = false,
	@JsonProperty("Gaze")
	val gaze: Boolean = false,
	@JsonProperty("GazeBlocked")
	val gazeBlocked: Boolean = false,
	@JsonProperty("Cursed")
	val cursed: List<String>? = null,
)
