// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanBuffType
import java.time.Instant

data class ClanBuffGainsWeek(
	@JsonProperty("WeekStart")
	val weekStart: Instant? = null,
	@JsonProperty("Totals")
	val totals: Map<ClanBuffType, ClanBuffGainSummary>? = null,
	@JsonProperty("Mine")
	val mine: Map<ClanBuffType, ClanBuffGainSummary>? = null,
)
