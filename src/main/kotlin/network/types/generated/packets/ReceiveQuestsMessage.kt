// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkQuestEntry

data class ReceiveQuestsMessage(
	@JsonProperty("DailyQuests")
	val dailyQuests: List<NetworkQuestEntry>? = null,
	@JsonProperty("WeeklyQuests")
	val weeklyQuests: List<NetworkQuestEntry>? = null,
	@JsonProperty("AvailableDailyRerolls")
	val availableDailyRerolls: Short = 0,
	@JsonProperty("AvailableWeeklyRerolls")
	val availableWeeklyRerolls: Short = 0,
) : NetworkMessage()
