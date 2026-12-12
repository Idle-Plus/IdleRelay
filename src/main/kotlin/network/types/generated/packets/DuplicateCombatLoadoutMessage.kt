// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class DuplicateCombatLoadoutMessage(
	@JsonProperty("LoadoutId")
	val loadoutId: Int = 0,
	@JsonProperty("Name")
	val name: String? = null,
) : NetworkMessage()
