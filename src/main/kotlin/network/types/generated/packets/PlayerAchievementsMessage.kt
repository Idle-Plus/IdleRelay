// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerAchievementsMessage(
	@JsonProperty("FeatureEnabled")
	val featureEnabled: Boolean = false,
	@JsonProperty("Unlocked")
	val unlocked: Map<Int, Long>? = null,
	@JsonProperty("Progress")
	val progress: Map<Int, Long>? = null,
	@JsonProperty("ExterminatedMonsters")
	val exterminatedMonsters: List<String>? = null,
) : NetworkMessage()
