// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.GameMode

data class ExperienceModifierSetting(
	@JsonProperty("gameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("experienceModifier")
	val experienceModifier: Float = 0f,
	@JsonProperty("dropRateModifier")
	val dropRateModifier: Float = 0f,
	@JsonProperty("clanCreditModifier")
	val clanCreditModifier: Float = 0f,
	@JsonProperty("bossKeyDropRateModifier")
	val bossKeyDropRateModifier: Float = 0f,
)
