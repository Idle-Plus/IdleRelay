// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class GuildStateBuffs(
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
	@JsonProperty("ActiveBuffs")
	val activeBuffs: List<ActiveClanBuff>? = null,
	@JsonProperty("HasGainHistory")
	val hasGainHistory: Boolean = false,
)
