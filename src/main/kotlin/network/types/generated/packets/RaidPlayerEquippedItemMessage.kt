// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class RaidPlayerEquippedItemMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("UnequippedItemId")
	val unequippedItemId: Int = 0,
) : NetworkMessage()
