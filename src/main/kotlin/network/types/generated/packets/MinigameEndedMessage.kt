// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class MinigameEndedMessage(
	@JsonProperty("ItemRewards")
	val itemRewards: Map<Int, Int>? = null,
	@JsonProperty("GainedExperience")
	val gainedExperience: Int = 0,
	@JsonProperty("NextMinigameStartTimeTicks")
	val nextMinigameStartTimeTicks: Long = 0,
	@JsonProperty("NextMinigameType")
	val nextMinigameType: Skill = Skill.None,
	@JsonProperty("ItemsAlreadyClaimed")
	val itemsAlreadyClaimed: Boolean = false,
	@JsonProperty("Progress")
	val progress: Int = 0,
	@JsonProperty("Multiplier")
	val multiplier: Short = 0,
) : NetworkMessage()
