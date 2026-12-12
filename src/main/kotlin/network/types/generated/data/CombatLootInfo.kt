// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.StorageType

data class CombatLootInfo(
	@JsonProperty("ReceivedLoot")
	val receivedLoot: Map<Int, Int>? = null,
	@JsonProperty("StorageType")
	val storageType: StorageType = StorageType.None,
	@JsonProperty("SoldItemId")
	val soldItemId: Int? = null,
	@JsonProperty("SoldItemAmount")
	val soldItemAmount: Int? = null,
)
