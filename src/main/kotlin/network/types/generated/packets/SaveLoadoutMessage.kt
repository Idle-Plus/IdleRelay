// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SaveLoadoutMessage(
	@JsonProperty("Index")
	val index: Short = 0,
	@JsonProperty("ItemIds")
	val itemIds: List<Int>? = null,
	@JsonProperty("NewName")
	val newName: String? = null,
) : NetworkMessage()
