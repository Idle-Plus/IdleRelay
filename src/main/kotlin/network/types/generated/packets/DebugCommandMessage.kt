// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class DebugCommandMessage(
	@JsonProperty("Command")
	val command: String? = null,
) : NetworkMessage()
