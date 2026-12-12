// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.RaidCitadelEnemyType

data class RaidCitadelHitEnemyMessage(
	@JsonProperty("EnemyType")
	val enemyType: RaidCitadelEnemyType = RaidCitadelEnemyType.Melee,
	@JsonProperty("EnemiesKilled")
	val enemiesKilled: Short = 0,
	@JsonProperty("CitadelOffencePercentage")
	val citadelOffencePercentage: Short = 0,
) : NetworkMessage()
