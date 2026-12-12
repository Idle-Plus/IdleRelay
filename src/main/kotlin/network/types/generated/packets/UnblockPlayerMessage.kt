// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class UnblockPlayerMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("UnblockInChatToo")
	val unblockInChatToo: Boolean = false,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
) : NetworkMessage()
