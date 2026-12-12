// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class FriendActionResultMessage(
	@JsonProperty("Success")
	val success: Boolean = false,
	@JsonProperty("LocKey")
	val locKey: String? = null,
	@JsonProperty("Arg")
	val arg: String? = null,
) : NetworkMessage()
