// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class RaidPartyDefeatedMessage(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
) : NetworkMessage()
