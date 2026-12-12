// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class InventoryItemSwapMessage(
	@JsonProperty("FromSlot")
	val fromSlot: Int = 0,
	@JsonProperty("ToSlot")
	val toSlot: Int = 0,
) : NetworkMessage()
