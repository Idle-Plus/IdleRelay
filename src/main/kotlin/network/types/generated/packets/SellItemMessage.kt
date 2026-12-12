// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SellItemMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("ItemsToAdd")
	val itemsToAdd: Map<Int, Int>? = null,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: Map<Int, Int>? = null,
) : NetworkMessage()
