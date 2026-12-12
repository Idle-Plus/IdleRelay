// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ErrorType

data class ErrorMessage(
	@JsonProperty("Error")
	val error: ErrorType = ErrorType.None,
	@JsonProperty("LocKey")
	val locKey: String? = null,
	@JsonProperty("ConfigVersion")
	val configVersion: Int = 0,
) : NetworkMessage()
