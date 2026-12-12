// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GuildRequestResultMessage(
	@JsonProperty("AssociatedPlayer")
	val associatedPlayer: String? = null,
	@JsonProperty("MessageType")
	val messageType: Int = 0,
) : NetworkMessage()
