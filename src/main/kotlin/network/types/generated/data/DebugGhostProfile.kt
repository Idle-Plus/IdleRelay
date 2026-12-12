// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class DebugGhostProfile(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("GameMode")
	val gameMode: String? = null,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("EquippedTitle")
	val equippedTitle: String? = null,
	@JsonProperty("SkillExperiences")
	val skillExperiences: Map<Skill, Double>? = null,
	@JsonProperty("Equipment")
	val equipment: List<Int>? = null,
	@JsonProperty("WardrobeEquipped")
	val wardrobeEquipped: List<Int>? = null,
	@JsonProperty("Upgrades")
	val upgrades: Map<String, Int>? = null,
	@JsonProperty("PvmStats")
	val pvmStats: Map<PvmStatType, Int>? = null,
	@JsonProperty("CreditsAcquiredForClan")
	val creditsAcquiredForClan: Int = 0,
)
