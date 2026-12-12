// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ClanQuestObjective(
	@JsonProperty("EntityId")
	val entityId: Int = 0,
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("IsRitual")
	val isRitual: Boolean = false,
	@JsonProperty("IsTowerFloors")
	val isTowerFloors: Boolean = false,
	@JsonProperty("MinWave")
	val minWave: Int = 0,
	@JsonProperty("WaveBasePoints")
	val waveBasePoints: Int = 0,
	@JsonProperty("WavePointsGrowth")
	val wavePointsGrowth: Int = 0,
	@JsonProperty("LevelRequirement")
	val levelRequirement: Int = 0,
	@JsonProperty("TierPercentile")
	val tierPercentile: Int = 0,
	@JsonProperty("TierLevel")
	val tierLevel: Int = 0,
	@JsonProperty("PerMemberGoal")
	val perMemberGoal: Int = 0,
	@JsonProperty("EffortShare")
	val effortShare: Double = 0.0,
	@JsonProperty("IsBoss")
	val isBoss: Boolean = false,
	@JsonProperty("Required")
	val required: Int = 0,
	@JsonProperty("Contributed")
	val contributed: Int = 0,
	@JsonProperty("Contributions")
	val contributions: Map<String, Int>? = null,
	@JsonProperty("IsCompleted")
	val isCompleted: Boolean = false,
)
