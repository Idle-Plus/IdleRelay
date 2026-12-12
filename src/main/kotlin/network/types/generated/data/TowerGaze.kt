// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class TowerGaze(
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("Blocked")
	val blocked: Boolean = false,
	@JsonProperty("CursedKeys")
	val cursedKeys: List<Int>? = null,
)
