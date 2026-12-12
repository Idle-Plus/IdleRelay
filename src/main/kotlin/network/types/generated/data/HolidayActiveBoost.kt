// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.HolidayBoostType
import dev.uraxys.idleclient.network.types.generated.enums.HolidayDropArea
import java.time.Instant

data class HolidayActiveBoost(
	@JsonProperty("Type")
	val type: HolidayBoostType = HolidayBoostType.None,
	@JsonProperty("Area")
	val area: HolidayDropArea = HolidayDropArea.None,
	@JsonProperty("Multiplier")
	val multiplier: Float = 0f,
	@JsonProperty("StartUtc")
	val startUtc: Instant? = null,
	@JsonProperty("EndUtc")
	val endUtc: Instant? = null,
)
