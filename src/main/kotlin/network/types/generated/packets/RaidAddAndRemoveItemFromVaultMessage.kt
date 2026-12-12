// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdWithCost

data class RaidAddAndRemoveItemFromVaultMessage(
	@JsonProperty("ItemIdToAdd")
	val itemIdToAdd: Int = 0,
	@JsonProperty("AmountToAdd")
	val amountToAdd: Int = 0,
	@JsonProperty("ItemsToRemove")
	val itemsToRemove: List<ItemIdWithCost>? = null,
	@JsonProperty("PlayerId")
	val playerId: Short = 0,
) : NetworkMessage()
