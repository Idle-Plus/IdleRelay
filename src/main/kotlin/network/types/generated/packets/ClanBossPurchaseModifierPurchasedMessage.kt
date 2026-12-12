// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanBossModifierType
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventBossType

data class ClanBossPurchaseModifierPurchasedMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("BossType")
	val bossType: ClanEventBossType = ClanEventBossType.None,
	@JsonProperty("ModifierType")
	val modifierType: ClanBossModifierType = ClanBossModifierType.None,
	@JsonProperty("NewTier")
	val newTier: Int = 0,
	@JsonProperty("ClanCreditsAfterPurchase")
	val clanCreditsAfterPurchase: Int = 0,
) : NetworkMessage()
