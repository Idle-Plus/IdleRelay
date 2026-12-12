// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.PlayerRewardType

data class AfkRaidRewardInfo(
	@JsonProperty("ItemRewards")
	val itemRewards: Map<Int, Int>? = null,
	@JsonProperty("RewardTypes")
	val rewardTypes: Map<PlayerRewardType, Int>? = null,
	@JsonProperty("DurationMs")
	val durationMs: Double = 0.0,
	@JsonProperty("CompletedRuns")
	val completedRuns: Int = 0,
)
