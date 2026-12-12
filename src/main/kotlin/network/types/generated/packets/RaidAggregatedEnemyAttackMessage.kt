// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.EnemyAttackInfo
import dev.uraxys.idleclient.network.types.generated.data.RaidEnemyThreat
import dev.uraxys.idleclient.network.types.generated.enums.RaidType

data class RaidAggregatedEnemyAttackMessage(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("EnemyAttacks")
	val enemyAttacks: List<EnemyAttackInfo>? = null,
	@JsonProperty("Threats")
	val threats: List<RaidEnemyThreat>? = null,
) : NetworkMessage()
