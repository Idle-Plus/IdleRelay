// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class LeftGroupCombatMessage(
	@JsonProperty("LeaveHandled")
	val leaveHandled: Boolean = false,
	@JsonProperty("FoodFromInventory")
	val foodFromInventory: List<Int>? = null,
	@JsonProperty("FoodFromStorage")
	val foodFromStorage: List<Int>? = null,
) : NetworkMessage()
