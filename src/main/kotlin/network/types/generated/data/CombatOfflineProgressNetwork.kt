// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class CombatOfflineProgressNetwork(
	@JsonProperty("ReceivedLoot")
	val receivedLoot: Map<Int, Int>? = null,
	@JsonProperty("ConsumedFood")
	val consumedFood: Map<Int, Int>? = null,
	@JsonProperty("ExperiencesReceived")
	val experiencesReceived: Map<Short, Int>? = null,
	@JsonProperty("LevelsReceived")
	val levelsReceived: Map<Short, Int>? = null,
	@JsonProperty("MonsterKillsByTaskId")
	val monsterKillsByTaskId: Map<Int, Int>? = null,
	@JsonProperty("LostItems")
	val lostItems: Map<Int, Int>? = null,
	@JsonProperty("ExterminatingPointsReceived")
	val exterminatingPointsReceived: Int = 0,
	@JsonProperty("PlayerDied")
	val playerDied: Boolean = false,
	@JsonProperty("TimeOfDeathMilliseconds")
	val timeOfDeathMilliseconds: Double = 0.0,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("UsedAmmoAmount")
	val usedAmmoAmount: Int = 0,
	@JsonProperty("KeysSaved")
	val keysSaved: Int = 0,
	@JsonProperty("ConsumedFoodFromStorage")
	val consumedFoodFromStorage: Map<Int, Int>? = null,
	@JsonProperty("AutoSoldItems")
	val autoSoldItems: Map<Int, Int>? = null,
	@JsonProperty("AutoSacrificedItems")
	val autoSacrificedItems: Map<Int, Int>? = null,
	@JsonProperty("RitualPowerGained")
	val ritualPowerGained: Long = 0,
	@JsonProperty("CombatEnded")
	val combatEnded: Boolean = false,
	@JsonProperty("TowerFloor")
	val towerFloor: Int = 0,
	@JsonProperty("TowerClears")
	val towerClears: Int = 0,
	@JsonProperty("TowerClanDropItemId")
	val towerClanDropItemId: Int = 0,
	@JsonProperty("TowerClanDropFloor")
	val towerClanDropFloor: Int = 0,
	@JsonProperty("TowerRepeatFloor")
	val towerRepeatFloor: Boolean = false,
	@JsonProperty("AuthoritativeState")
	val authoritativeState: OfflineProgressAuthoritativeState? = null,
)
