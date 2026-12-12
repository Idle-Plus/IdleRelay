// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanBuffType
import java.time.Instant

data class ActiveClanBuff(
	@JsonProperty("Type")
	val type: ClanBuffType = ClanBuffType.None,
	@JsonProperty("MagnitudePercent")
	val magnitudePercent: Int = 0,
	@JsonProperty("ExpiresAtUtc")
	val expiresAtUtc: Instant? = null,
	@JsonProperty("ClaimedWeekStart")
	val claimedWeekStart: Instant? = null,
	@JsonProperty("ClaimedBy")
	val claimedBy: String? = null,
	@JsonProperty("ClaimedAtUtc")
	val claimedAtUtc: Instant? = null,
	@JsonProperty("QuestGeneratedAtUtc")
	val questGeneratedAtUtc: Instant? = null,
)
