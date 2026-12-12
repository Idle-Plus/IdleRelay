// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventBossType

data class ClanBossPurchaseAllModifiersMessage(
	@JsonProperty("BossType")
	val bossType: ClanEventBossType = ClanEventBossType.None,
) : NetworkMessage()
