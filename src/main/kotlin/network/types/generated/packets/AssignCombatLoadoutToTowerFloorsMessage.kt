// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class AssignCombatLoadoutToTowerFloorsMessage(
	@JsonProperty("FromFloor")
	val fromFloor: Int = 0,
	@JsonProperty("ToFloor")
	val toFloor: Int = 0,
	@JsonProperty("LoadoutId")
	val loadoutId: Int = 0,
) : NetworkMessage()
