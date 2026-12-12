// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class WardrobeItemsReceivedMessage(
	@JsonProperty("CosmeticIds")
	val cosmeticIds: List<Int>? = null,
	@JsonProperty("Offline")
	val offline: Boolean = false,
) : NetworkMessage()
