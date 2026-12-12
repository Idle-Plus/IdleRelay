// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ResponseKickCombatGroupMemberMessage(
	@JsonProperty("MemberUsername")
	val memberUsername: String? = null,
	@JsonProperty("Success")
	val success: Boolean = false,
) : NetworkMessage()
