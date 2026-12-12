// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.AchievementUnlockEntry

data class AchievementsUnlockedMessage(
	@JsonProperty("Unlocks")
	val unlocks: List<AchievementUnlockEntry>? = null,
	@JsonProperty("TotalRetroactiveUnlocks")
	val totalRetroactiveUnlocks: Int = 0,
	@JsonProperty("TotalOfflineUnlocks")
	val totalOfflineUnlocks: Int = 0,
) : NetworkMessage()
