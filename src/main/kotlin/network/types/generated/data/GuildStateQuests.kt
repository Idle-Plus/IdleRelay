// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class GuildStateQuests(
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GenerationId")
	val generationId: String? = null,
	@JsonProperty("GenerationNumber")
	val generationNumber: Long = 0,
	@JsonProperty("GeneratedAtUtc")
	val generatedAtUtc: Instant? = null,
	@JsonProperty("Revision")
	val revision: Long = 0,
	@JsonProperty("ViewId")
	val viewId: String? = null,
	@JsonProperty("ViewVersion")
	val viewVersion: Long = 0,
	@JsonProperty("WeekStart")
	val weekStart: Instant? = null,
	@JsonProperty("WeekEnd")
	val weekEnd: Instant? = null,
	@JsonProperty("Quests")
	val quests: List<ClanQuest>? = null,
	@JsonProperty("RaidsUnlocked")
	val raidsUnlocked: Boolean? = null,
	@JsonProperty("RegularRerollsUsed")
	val regularRerollsUsed: Int = 0,
	@JsonProperty("RollItRerollsUsed")
	val rollItRerollsUsed: Int = 0,
	@JsonProperty("TokenRerollsUsed")
	val tokenRerollsUsed: Int = 0,
)
