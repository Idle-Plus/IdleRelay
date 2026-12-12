// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class IncomingFriendRequestEntry(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("TotalLevel")
	val totalLevel: Int = 0,
	@JsonProperty("Date")
	val date: Instant? = null,
)
