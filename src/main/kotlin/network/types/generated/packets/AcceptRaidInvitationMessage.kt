// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.RaidPlayerInfoToRelayToJoiningPlayer
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class AcceptRaidInvitationMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("ExistingPlayers")
	val existingPlayers: List<RaidPlayerInfoToRelayToJoiningPlayer>? = null,
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
) : NetworkMessage()
