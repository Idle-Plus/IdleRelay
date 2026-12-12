// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanBossLoot
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventBossType

data class ClanBossDefeatedMessage(
	@JsonProperty("BossType")
	val bossType: ClanEventBossType = ClanEventBossType.None,
	@JsonProperty("Loot")
	val loot: List<ClanBossLoot>? = null,
) : NetworkMessage()
