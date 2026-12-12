// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.CombatTeamPlayer
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle

data class StartCombatMessage(
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("EatPercentage")
	val eatPercentage: Short = 0,
	@JsonProperty("AttackStyleWeakness")
	val attackStyleWeakness: AttackStyle = AttackStyle.None,
	@JsonProperty("UsingPickyEater")
	val usingPickyEater: Boolean = false,
	@JsonProperty("IsGroup")
	val isGroup: Boolean = false,
	@JsonProperty("LocalMemberKey")
	val localMemberKey: Int = 0,
	@JsonProperty("BossKeyAccessConsumed")
	val bossKeyAccessConsumed: Boolean = false,
	@JsonProperty("FromTaskQueue")
	val fromTaskQueue: Boolean = false,
	@JsonProperty("UncollectedLoot")
	val uncollectedLoot: Map<Int, Int>? = null,
	@JsonProperty("KillGoal")
	val killGoal: Int = 0,
	@JsonProperty("EnemyTaskIds")
	val enemyTaskIds: List<Int>? = null,
	@JsonProperty("EnemyHealths")
	val enemyHealths: List<Int>? = null,
	@JsonProperty("EnemyRespawnMs")
	val enemyRespawnMs: List<Int>? = null,
	@JsonProperty("TeamMemberStats")
	val teamMemberStats: List<CombatTeamPlayer>? = null,
) : NetworkMessage()
