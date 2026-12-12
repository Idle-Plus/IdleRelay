// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class InvitePlayerToRaidsMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("AutoAcceptIfOwnCharacter")
	val autoAcceptIfOwnCharacter: Boolean = false,
	@JsonProperty("UsernameDisplay")
	val usernameDisplay: String? = null,
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("RequestResponse")
	val requestResponse: Boolean = false,
) : NetworkMessage()
