// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.UpgradeType
import java.time.Instant

data class GuildStateEconomy(
	@JsonProperty("ClanCredits")
	val clanCredits: Int? = null,
	@JsonProperty("AccumulatedCredits")
	val accumulatedCredits: Int? = null,
	@JsonProperty("InvokingPlayerHasClaimableLoot")
	val invokingPlayerHasClaimableLoot: Boolean? = null,
	@JsonProperty("UnlockedUpgrades")
	val unlockedUpgrades: List<UpgradeType>? = null,
	@JsonProperty("RepeatableUpgradeCounts")
	val repeatableUpgradeCounts: Map<UpgradeType, Int>? = null,
	@JsonProperty("PurchasedVaultSlots")
	val purchasedVaultSlots: Int? = null,
	@JsonProperty("VaultGoldAccessTier")
	val vaultGoldAccessTier: Int? = null,
	@JsonProperty("ClanBoundItems")
	val clanBoundItems: Map<Int, Int>? = null,
	@JsonProperty("ArcaneTowerHighestFloor")
	val arcaneTowerHighestFloor: Int? = null,
	@JsonProperty("OldestClanKeyUtc")
	val oldestClanKeyUtc: Instant? = null,
	@JsonProperty("ClanKeyGroups")
	val clanKeyGroups: List<TowerKeyGroup>? = null,
	@JsonProperty("ClanKeyGroupsMore")
	val clanKeyGroupsMore: Int? = null,
	@JsonProperty("TowerFirstChestsUsed")
	val towerFirstChestsUsed: List<Int>? = null,
	@JsonProperty("TowerFirstChestAsksLevel")
	val towerFirstChestAsksLevel: Boolean? = null,
	@JsonProperty("ArcaneTowerBestClearMs")
	val arcaneTowerBestClearMs: Map<Int, Int>? = null,
)
