// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ServerUpdateInfoMessage(
	@JsonProperty("Message")
	val message: String? = null,
) : NetworkMessage()
