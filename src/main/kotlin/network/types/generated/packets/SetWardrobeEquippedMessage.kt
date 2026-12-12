// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.EquipmentSlot

data class SetWardrobeEquippedMessage(
	@JsonProperty("Slot")
	val slot: EquipmentSlot = EquipmentSlot.None,
	@JsonProperty("CosmeticId")
	val cosmeticId: Int = 0,
) : NetworkMessage()
