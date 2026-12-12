// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerStorageReorderMessage(
	@JsonProperty("StorageType")
	val storageType: Short = 0,
	@JsonProperty("OrderedItemIds")
	val orderedItemIds: List<Int>? = null,
) : NetworkMessage()
