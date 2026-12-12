// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkInventoryItem

data class ReceiveMultipleChestLootMessage(
	@JsonProperty("ChestItemId")
	val chestItemId: Int = 0,
	@JsonProperty("Count")
	val count: Int = 0,
	@JsonProperty("CreditCount")
	val creditCount: Int = 0,
	@JsonProperty("ReceivedLoot")
	val receivedLoot: List<NetworkInventoryItem>? = null,
) : NetworkMessage()
