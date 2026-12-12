// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class CancelFriendRequestMessage(
	@JsonProperty("TargetUsername")
	val targetUsername: String? = null,
) : NetworkMessage()
