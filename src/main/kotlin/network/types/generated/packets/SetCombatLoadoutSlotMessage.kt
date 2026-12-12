// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SetCombatLoadoutSlotMessage(
	@JsonProperty("LoadoutId")
	val loadoutId: Int = 0,
	@JsonProperty("Slot")
	val slot: Int = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
) : NetworkMessage()
