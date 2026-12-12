// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.RaidType
import java.time.Instant

data class AfkRaidInfo(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("StartTimeUtc")
	val startTimeUtc: Instant? = null,
	@JsonProperty("WaveMilestoneRecord")
	val waveMilestoneRecord: WaveMilestoneRecord? = null,
)
