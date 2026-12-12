// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class WaveMilestoneRecord(
	@JsonProperty("Wave")
	val wave: Int = 0,
	@JsonProperty("BestTimeMs")
	val bestTimeMs: Long = 0,
	@JsonProperty("LastUpdatedUtc")
	val lastUpdatedUtc: Instant? = null,
)
