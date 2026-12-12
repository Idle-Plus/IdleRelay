// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanBossModifierType
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventBossType
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType

data class RequestClanBossInfoMessage(
	@JsonProperty("BossType")
	val bossType: ClanEventBossType = ClanEventBossType.None,
	@JsonProperty("Stats")
	val stats: Map<PvmStatType, Int>? = null,
	@JsonProperty("ActiveModifiers")
	val activeModifiers: Map<ClanBossModifierType, Int>? = null,
	@JsonProperty("PlayersInFight")
	val playersInFight: Short = 0,
) : NetworkMessage()
