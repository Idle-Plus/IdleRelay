// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class RegisterPushTokenMessage(
	@JsonProperty("Token")
	val token: String? = null,
	@JsonProperty("Platform")
	val platform: Short = 0,
	@JsonProperty("DeviceId")
	val deviceId: String? = null,
	@JsonProperty("DisabledCategories")
	val disabledCategories: Int = 0,
) : NetworkMessage()
