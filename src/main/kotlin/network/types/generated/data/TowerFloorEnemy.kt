// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle

data class TowerFloorEnemy(
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("MaxHealth")
	val maxHealth: Int = 0,
	@JsonProperty("LevelScale")
	val levelScale: Float = 0f,
	@JsonProperty("HealthScale")
	val healthScale: Float = 0f,
	@JsonProperty("Weakness")
	val weakness: AttackStyle = AttackStyle.None,
	@JsonProperty("SecondaryAttackStyle")
	val secondaryAttackStyle: AttackStyle = AttackStyle.None,
	@JsonProperty("SecondaryAttackChance")
	val secondaryAttackChance: Float = 0f,
	@JsonProperty("Bewitched")
	val bewitched: Boolean = false,
	@JsonProperty("GazeChance")
	val gazeChance: Int = 0,
	@JsonProperty("VolleyChance")
	val volleyChance: Int = 0,
	@JsonProperty("Unison")
	val unison: Boolean = false,
)
