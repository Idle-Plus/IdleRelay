// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class YoinkUpgradeProcMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("SavedByKeyStorage")
	val savedByKeyStorage: Boolean = false,
) : NetworkMessage()
