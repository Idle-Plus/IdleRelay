// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class InventorySwapItemsMessage(
	@JsonProperty("FromSlot")
	val fromSlot: List<Int>? = null,
	@JsonProperty("ToSlot")
	val toSlot: List<Int>? = null,
) : NetworkMessage()
