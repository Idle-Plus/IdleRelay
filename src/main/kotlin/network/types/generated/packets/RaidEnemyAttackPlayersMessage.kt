// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.RaidEnemyThreat
import dev.uraxys.idleclient.network.types.generated.data.RaidPlayerGotHit
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class RaidEnemyAttackPlayersMessage(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("DamagedPlayers")
	val damagedPlayers: Map<String, RaidPlayerGotHit>? = null,
	@JsonProperty("Threat")
	val threat: RaidEnemyThreat? = null,
) : NetworkMessage()
