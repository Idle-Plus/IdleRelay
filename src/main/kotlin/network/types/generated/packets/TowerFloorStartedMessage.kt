// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TowerFloorEnemy

data class TowerFloorStartedMessage(
	@JsonProperty("Floor")
	val floor: Int = 0,
	@JsonProperty("IsBoss")
	val isBoss: Boolean = false,
	@JsonProperty("Enemies")
	val enemies: List<TowerFloorEnemy>? = null,
	@JsonProperty("EnrageAfterMs")
	val enrageAfterMs: Int = 0,
	@JsonProperty("MemberHealths")
	val memberHealths: List<Int>? = null,
	@JsonProperty("EnemyRoundMs")
	val enemyRoundMs: Int = 0,
) : NetworkMessage()
