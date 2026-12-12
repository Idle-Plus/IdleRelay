// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SendItemsToPlayerMessage(
	@JsonProperty("Items")
	val items: Map<Int, Int>? = null,
	@JsonProperty("UserSendingItem")
	val userSendingItem: String? = null,
	@JsonProperty("UserReceivingItem")
	val userReceivingItem: String? = null,
	@JsonProperty("UserReceivingItemDisplayName")
	val userReceivingItemDisplayName: String? = null,
) : NetworkMessage()
