// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.RaidPhase
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class StartRaidMessage(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("Nodes")
	val nodes: List<RaidPhase>? = null,
	@JsonProperty("MeleeEnemies")
	val meleeEnemies: Int = 0,
	@JsonProperty("ArcheryEnemies")
	val archeryEnemies: Int = 0,
	@JsonProperty("MagicEnemies")
	val magicEnemies: Int = 0,
) : NetworkMessage()
