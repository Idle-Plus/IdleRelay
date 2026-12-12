// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class HolidayHuntFindEntry(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("CosmeticId")
	val cosmeticId: Int = 0,
	@JsonProperty("AtUtc")
	val atUtc: Instant? = null,
)
