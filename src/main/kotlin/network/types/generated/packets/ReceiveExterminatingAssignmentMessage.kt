// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ActiveExterminatingAssignment

data class ReceiveExterminatingAssignmentMessage(
	@JsonProperty("Assignment")
	val assignment: ActiveExterminatingAssignment? = null,
	@JsonProperty("StartCombat")
	val startCombat: Boolean = false,
	@JsonProperty("CancelExistingOne")
	val cancelExistingOne: Boolean = false,
) : NetworkMessage()
