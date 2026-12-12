// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ExterminatingShopUnlockType
import dev.uraxys.idleclient.network.types.generated.enums.PotionType
import dev.uraxys.idleclient.network.types.generated.enums.UpgradeType

data class DebugStateSyncMessage(
	@JsonProperty("SkillExperiencesJson")
	val skillExperiencesJson: String? = null,
	@JsonProperty("Upgrades")
	val upgrades: Map<UpgradeType, Int>? = null,
	@JsonProperty("DisabledUpgrades")
	val disabledUpgrades: List<UpgradeType>? = null,
	@JsonProperty("EquipmentJson")
	val equipmentJson: String? = null,
	@JsonProperty("EquippedAmmunitionAmount")
	val equippedAmmunitionAmount: Int = 0,
	@JsonProperty("SerializedItemEnchantments")
	val serializedItemEnchantments: String? = null,
	@JsonProperty("PotionEffects")
	val potionEffects: Map<PotionType, Int>? = null,
	@JsonProperty("ExterminatingPoints")
	val exterminatingPoints: Int? = null,
	@JsonProperty("UnlockedExterminatingPurchases")
	val unlockedExterminatingPurchases: List<ExterminatingShopUnlockType>? = null,
	@JsonProperty("RefreshQuests")
	val refreshQuests: Boolean = false,
	@JsonProperty("RefreshPets")
	val refreshPets: Boolean = false,
	@JsonProperty("RefreshPvmStats")
	val refreshPvmStats: Boolean = false,
	@JsonProperty("RefreshClanPvmStats")
	val refreshClanPvmStats: Boolean = false,
	@JsonProperty("RefreshCombatLoadouts")
	val refreshCombatLoadouts: Boolean = false,
	@JsonProperty("RefreshAchievements")
	val refreshAchievements: Boolean = false,
	@JsonProperty("ResetTokenRanks")
	val resetTokenRanks: Boolean = false,
	@JsonProperty("ResetDailyBoost")
	val resetDailyBoost: Boolean = false,
) : NetworkMessage()
