// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceivePlayerRenamedMessage(
	@JsonProperty("Handle")
	val handle: String? = null,
	@JsonProperty("NewDisplayName")
	val newDisplayName: String? = null,
	@JsonProperty("OldDisplayName")
	val oldDisplayName: String? = null,
) : NetworkMessage()
