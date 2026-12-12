// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiveChestLootMessage(
	@JsonProperty("ChestItemId")
	val chestItemId: Int = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("CreditCount")
	val creditCount: Int = 0,
) : NetworkMessage()
