// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class QuestLoginObject(
	@JsonProperty("AvailableDailyQuestCount")
	val availableDailyQuestCount: Int = 0,
	@JsonProperty("AvailableWeeklyQuestCount")
	val availableWeeklyQuestCount: Int = 0,
	@JsonProperty("HasAvailableQuests")
	val hasAvailableQuests: Boolean = false,
)
