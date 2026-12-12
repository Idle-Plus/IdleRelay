// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import java.time.Instant

data class ReceiveFriendRequestMessage(
	@JsonProperty("FromUsername")
	val fromUsername: String? = null,
	@JsonProperty("FromDisplayName")
	val fromDisplayName: String? = null,
	@JsonProperty("TotalLevel")
	val totalLevel: Int = 0,
	@JsonProperty("Date")
	val date: Instant? = null,
) : NetworkMessage()
