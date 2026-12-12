// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class PvmBestRecord(
	@JsonProperty("BestTimeMs")
	val bestTimeMs: Long = 0,
	@JsonProperty("HighestWave")
	val highestWave: Int? = null,
	@JsonProperty("LastUpdatedUtc")
	val lastUpdatedUtc: Instant? = null,
)
