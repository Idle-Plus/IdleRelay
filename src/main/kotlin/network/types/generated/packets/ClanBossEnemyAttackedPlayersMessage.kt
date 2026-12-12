// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.DamageTakenAndCurrentHealth

data class ClanBossEnemyAttackedPlayersMessage(
	@JsonProperty("PlayerDamagesByIndex")
	val playerDamagesByIndex: Map<Short, DamageTakenAndCurrentHealth>? = null,
	@JsonProperty("PlayersKilledById")
	val playersKilledById: List<Short>? = null,
	@JsonProperty("Volley")
	val volley: Boolean = false,
	@JsonProperty("Gaze")
	val gaze: Boolean = false,
	@JsonProperty("GazeBlocked")
	val gazeBlocked: Boolean = false,
	@JsonProperty("CursedIds")
	val cursedIds: List<Short>? = null,
) : NetworkMessage()
