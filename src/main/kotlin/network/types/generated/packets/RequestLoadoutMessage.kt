// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class RequestLoadoutMessage(
	@JsonProperty("Index")
	val index: Short = 0,
	@JsonProperty("InitialRequest")
	val initialRequest: Boolean = false,
) : NetworkMessage()
