// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.CombatLoadout

data class CombatLoadoutCreatedMessage(
	@JsonProperty("Loadout")
	val loadout: CombatLoadout? = null,
) : NetworkMessage()
