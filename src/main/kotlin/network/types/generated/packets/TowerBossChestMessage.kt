// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TowerChestHit
import dev.uraxys.idleclient.network.types.generated.data.TowerChestMember

data class TowerBossChestMessage(
	@JsonProperty("Floor")
	val floor: Int = 0,
	@JsonProperty("FirstClear")
	val firstClear: Boolean = false,
	@JsonProperty("NoChest")
	val noChest: Boolean = false,
	@JsonProperty("KeySpent")
	val keySpent: Boolean = false,
	@JsonProperty("KeyKept")
	val keyKept: Boolean = false,
	@JsonProperty("ClanBoundItemId")
	val clanBoundItemId: Int = 0,
	@JsonProperty("Hits")
	val hits: List<TowerChestHit>? = null,
	@JsonProperty("KeepChancePercent")
	val keepChancePercent: Int = 0,
	@JsonProperty("BaseKeepChancePercent")
	val baseKeepChancePercent: Int = 0,
	@JsonProperty("KeySaverBonusPercent")
	val keySaverBonusPercent: Int = 0,
	@JsonProperty("KeySaverOwners")
	val keySaverOwners: Int = 0,
	@JsonProperty("SocietyTier")
	val societyTier: Int = 0,
	@JsonProperty("Members")
	val members: List<TowerChestMember>? = null,
	@JsonProperty("FirstChestMinTotalLevel")
	val firstChestMinTotalLevel: Int = 0,
) : NetworkMessage()
