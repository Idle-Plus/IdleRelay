// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class CofferSacrificeItemsMessage(
	@JsonProperty("Items")
	val items: Map<Int, Int>? = null,
	@JsonProperty("RitualPowerGained")
	val ritualPowerGained: Long = 0,
) : NetworkMessage()
