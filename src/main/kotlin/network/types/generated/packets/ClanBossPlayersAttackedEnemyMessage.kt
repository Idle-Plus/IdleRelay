// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ClanBossPlayersAttackedEnemyMessage(
	@JsonProperty("PlayerDamagesByIndex")
	val playerDamagesByIndex: Map<Short, Int>? = null,
	@JsonProperty("PlayerZapsByIndex")
	val playerZapsByIndex: Map<Short, Int>? = null,
	@JsonProperty("PlayerExperiencesByIndex")
	val playerExperiencesByIndex: Map<Short, Map<Skill, Float>>? = null,
	@JsonProperty("PlayerAttackIntervalMs")
	val playerAttackIntervalMs: Int = 0,
) : NetworkMessage()
