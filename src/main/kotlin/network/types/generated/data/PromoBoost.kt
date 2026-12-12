// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.PromoBoostType
import java.time.Instant

data class PromoBoost(
	@JsonProperty("Type")
	val type: PromoBoostType = PromoBoostType.None,
	@JsonProperty("Modifier")
	val modifier: Float = 0f,
	@JsonProperty("StartUtc")
	val startUtc: Instant? = null,
	@JsonProperty("EndUtc")
	val endUtc: Instant? = null,
)
