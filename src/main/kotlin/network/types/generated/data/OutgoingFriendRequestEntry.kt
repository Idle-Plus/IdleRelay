// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class OutgoingFriendRequestEntry(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("Date")
	val date: Instant? = null,
)
