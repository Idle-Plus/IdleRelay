// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SendItemToPlayerMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("UserSendingItem")
	val userSendingItem: String? = null,
	@JsonProperty("UserReceivingItem")
	val userReceivingItem: String? = null,
	@JsonProperty("UserReceivingItemDisplayName")
	val userReceivingItemDisplayName: String? = null,
) : NetworkMessage()
