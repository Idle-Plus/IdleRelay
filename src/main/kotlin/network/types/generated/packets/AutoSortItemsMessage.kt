// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ItemCategory

data class AutoSortItemsMessage(
	@JsonProperty("OrderedCategories")
	val orderedCategories: List<ItemCategory>? = null,
	@JsonProperty("IsClanVault")
	val isClanVault: Boolean = false,
	@JsonProperty("SortedSlotItemIds")
	val sortedSlotItemIds: List<Int>? = null,
	@JsonProperty("SortedSlotItemAmounts")
	val sortedSlotItemAmounts: List<Int>? = null,
) : NetworkMessage()
