// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiveCombatTeamInvitationMessage(
	@JsonProperty("FromUsername")
	val fromUsername: String? = null,
	@JsonProperty("FromDisplayName")
	val fromDisplayName: String? = null,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("AutoAcceptIfOwnCharacter")
	val autoAcceptIfOwnCharacter: Boolean = false,
) : NetworkMessage()
