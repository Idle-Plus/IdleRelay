// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiveGuildApplicationMessage(
	@JsonProperty("PlayerApplying")
	val playerApplying: String? = null,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("PlayerTotalLevel")
	val playerTotalLevel: Int = 0,
) : NetworkMessage()
