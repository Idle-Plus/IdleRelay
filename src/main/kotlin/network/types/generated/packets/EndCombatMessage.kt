// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.CombatEndReason

data class EndCombatMessage(
	@JsonProperty("Reason")
	val reason: CombatEndReason = CombatEndReason.Undefined,
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("IsContinuing")
	val isContinuing: Boolean = false,
) : NetworkMessage()
