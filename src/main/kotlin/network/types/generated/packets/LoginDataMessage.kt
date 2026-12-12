// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.AccountRestrictions
import dev.uraxys.idleclient.network.types.generated.data.ActiveExterminatingAssignment
import dev.uraxys.idleclient.network.types.generated.data.AfkRaidInfo
import dev.uraxys.idleclient.network.types.generated.data.ClientFeatureSettings
import dev.uraxys.idleclient.network.types.generated.data.CombatOfflineProgressNetwork
import dev.uraxys.idleclient.network.types.generated.data.ExperienceModifierSetting
import dev.uraxys.idleclient.network.types.generated.data.GuildEventLobbyState
import dev.uraxys.idleclient.network.types.generated.data.GuildInvitation
import dev.uraxys.idleclient.network.types.generated.data.HolidayActiveBoost
import dev.uraxys.idleclient.network.types.generated.data.PetOfflineProgression
import dev.uraxys.idleclient.network.types.generated.data.PromoBoost
import dev.uraxys.idleclient.network.types.generated.data.PurchaseLimitScopeCountDto
import dev.uraxys.idleclient.network.types.generated.data.PvmBestRecord
import dev.uraxys.idleclient.network.types.generated.data.QuestLoginObject
import dev.uraxys.idleclient.network.types.generated.data.Sale
import dev.uraxys.idleclient.network.types.generated.data.ServerLoginTimings
import dev.uraxys.idleclient.network.types.generated.data.ShopListingItem
import dev.uraxys.idleclient.network.types.generated.data.SkillingOfflineProgressNetwork
import dev.uraxys.idleclient.network.types.generated.data.TaskQueueState
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle
import dev.uraxys.idleclient.network.types.generated.enums.ExterminatingShopUnlockType
import dev.uraxys.idleclient.network.types.generated.enums.FTUEStage
import dev.uraxys.idleclient.network.types.generated.enums.GameMode
import dev.uraxys.idleclient.network.types.generated.enums.HolidayEvent
import dev.uraxys.idleclient.network.types.generated.enums.PlayerRewardType
import dev.uraxys.idleclient.network.types.generated.enums.PotionType
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType
import dev.uraxys.idleclient.network.types.generated.enums.RaidType
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.UpgradeType
import java.math.BigDecimal
import java.time.Instant

data class LoginDataMessage(
	@JsonProperty("SupportsPresenceTelemetry")
	val supportsPresenceTelemetry: Boolean = false,
	@JsonProperty("Test")
	val test: Int = 0,
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("CreationDate")
	val creationDate: Instant? = null,
	@JsonProperty("SkillExperiencesJson")
	val skillExperiencesJson: String? = null,
	@JsonProperty("InventoryJson")
	val inventoryJson: String? = null,
	@JsonProperty("InventoryItemIds")
	val inventoryItemIds: List<Int>? = null,
	@JsonProperty("InventoryAmounts")
	val inventoryAmounts: List<Int>? = null,
	@JsonProperty("Gold")
	val gold: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("InventoryIsPostOfflineProgress")
	val inventoryIsPostOfflineProgress: Boolean = false,
	@JsonProperty("EquipmentJson")
	val equipmentJson: String? = null,
	@JsonProperty("EquippedAmmunitionAmount")
	val equippedAmmunitionAmount: Int = 0,
	@JsonProperty("NewPlayer")
	val newPlayer: Boolean = false,
	@JsonProperty("Health")
	val health: Int = 0,
	@JsonProperty("IsVerified")
	val isVerified: Boolean = false,
	@JsonProperty("PremiumEndDate")
	val premiumEndDate: Instant? = null,
	@JsonProperty("IsPremiumPlus")
	val isPremiumPlus: Boolean = false,
	@JsonProperty("UnlockedBossHunter")
	val unlockedBossHunter: Boolean = false,
	@JsonProperty("UnlockedAutoLoadouts")
	val unlockedAutoLoadouts: Boolean = false,
	@JsonProperty("HasTowerClimber")
	val hasTowerClimber: Boolean = false,
	@JsonProperty("HolidayHeroPermanent")
	val holidayHeroPermanent: Boolean = false,
	@JsonProperty("HolidayHeroUntilUtc")
	val holidayHeroUntilUtc: Instant? = null,
	@JsonProperty("Upgrades")
	val upgrades: Map<UpgradeType, Int>? = null,
	@JsonProperty("DisabledUpgrades")
	val disabledUpgrades: List<UpgradeType>? = null,
	@JsonProperty("CombatStyle")
	val combatStyle: Short = 0,
	@JsonProperty("ArcheryCombatStyle")
	val archeryCombatStyle: Short = 0,
	@JsonProperty("MagicCombatStyle")
	val magicCombatStyle: Short = 0,
	@JsonProperty("AutoEatPercentage")
	val autoEatPercentage: Short = 0,
	@JsonProperty("UsedBossKey")
	val usedBossKey: Int = 0,
	@JsonProperty("KronosAttackStyleWeakness")
	val kronosAttackStyleWeakness: AttackStyle = AttackStyle.None,
	@JsonProperty("TutorialStage")
	val tutorialStage: FTUEStage = FTUEStage.BeginTutorialStage,
	@JsonProperty("GameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("AccountRestrictions")
	val accountRestrictions: AccountRestrictions? = null,
	@JsonProperty("ConfigVersion")
	val configVersion: Int = 0,
	@JsonProperty("GuildStateMessage")
	val guildStateMessage: ReceiveGuildStateMessage? = null,
	@JsonProperty("GuildLobbyStates")
	val guildLobbyStates: List<GuildEventLobbyState>? = null,
	@JsonProperty("OfflineTime")
	val offlineTime: String? = null,
	@JsonProperty("SkillingOfflineProgress")
	val skillingOfflineProgress: SkillingOfflineProgressNetwork? = null,
	@JsonProperty("CombatOfflineProgress")
	val combatOfflineProgress: CombatOfflineProgressNetwork? = null,
	@JsonProperty("CombatKillGoalRemaining")
	val combatKillGoalRemaining: Int = 0,
	@JsonProperty("ItemsSoldOffline")
	val itemsSoldOffline: List<ShopListingItem>? = null,
	@JsonProperty("SerializedPlayerToggleableSettings")
	val serializedPlayerToggleableSettings: String? = null,
	@JsonProperty("AutoSellCombatItems")
	val autoSellCombatItems: List<Int>? = null,
	@JsonProperty("AutoSacrificeCombatItems")
	val autoSacrificeCombatItems: Boolean = false,
	@JsonProperty("AdsWatchedToday")
	val adsWatchedToday: Short = 0,
	@JsonProperty("LastAdWatchedTimestampTicks")
	val lastAdWatchedTimestampTicks: Long = 0,
	@JsonProperty("AdBoostedSeconds")
	val adBoostedSeconds: Int = 0,
	@JsonProperty("AdBoostPaused")
	val adBoostPaused: Boolean = false,
	@JsonProperty("PromoBoosts")
	val promoBoosts: List<PromoBoost>? = null,
	@JsonProperty("PurchasedInventorySlots")
	val purchasedInventorySlots: Int = 0,
	@JsonProperty("ActivePotionEffects")
	val activePotionEffects: Map<PotionType, Int>? = null,
	@JsonProperty("SerializedItemEnchantments")
	val serializedItemEnchantments: String? = null,
	@JsonProperty("GuildInvitations")
	val guildInvitations: List<GuildInvitation>? = null,
	@JsonProperty("EnabledConsumables")
	val enabledConsumables: List<Int>? = null,
	@JsonProperty("QuestLoginObject")
	val questLoginObject: QuestLoginObject? = null,
	@JsonProperty("QuesterUnlocked")
	val questerUnlocked: Boolean = false,
	@JsonProperty("PetOfflineProgress")
	val petOfflineProgress: PetOfflineProgression? = null,
	@JsonProperty("PetBackupOfflineProgress")
	val petBackupOfflineProgress: PetOfflineProgression? = null,
	@JsonProperty("ActivePetSkill")
	val activePetSkill: Skill = Skill.None,
	@JsonProperty("PetTaskId")
	val petTaskId: Short = 0,
	@JsonProperty("ItemsInWithdrawalBox")
	val itemsInWithdrawalBox: Boolean = false,
	@JsonProperty("ExterminatingPoints")
	val exterminatingPoints: Int = 0,
	@JsonProperty("ActiveExterminatingAssignment")
	val activeExterminatingAssignment: ActiveExterminatingAssignment? = null,
	@JsonProperty("ExterminatorUnlocked")
	val exterminatorUnlocked: Boolean = false,
	@JsonProperty("UnlockedExterminatingPurchases")
	val unlockedExterminatingPurchases: List<ExterminatingShopUnlockType>? = null,
	@JsonProperty("PlayerRewards")
	val playerRewards: Map<PlayerRewardType, Int>? = null,
	@JsonProperty("Stats")
	val stats: Map<PvmStatType, Int>? = null,
	@JsonProperty("PvmBestTimes")
	val pvmBestTimes: Map<PvmStatType, PvmBestRecord>? = null,
	@JsonProperty("AfkRaidInfo")
	val afkRaidInfo: AfkRaidInfo? = null,
	@JsonProperty("UnlockedAFKRaids")
	val unlockedAFKRaids: List<RaidType>? = null,
	@JsonProperty("PurchaseLimitCounts")
	val purchaseLimitCounts: List<PurchaseLimitScopeCountDto>? = null,
	@JsonProperty("ServerId")
	val serverId: String? = null,
	@JsonProperty("ActiveHolidayEvent")
	val activeHolidayEvent: HolidayEvent = HolidayEvent.None,
	@JsonProperty("ActiveSales")
	val activeSales: List<Sale>? = null,
	@JsonProperty("InvocationCofferGold")
	val invocationCofferGold: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("InvocationRitualPower")
	val invocationRitualPower: Long = 0,
	@JsonProperty("ExperienceModifierSettings")
	val experienceModifierSettings: List<ExperienceModifierSetting>? = null,
	@JsonProperty("ClientFeatureSettings")
	val clientFeatureSettings: ClientFeatureSettings? = null,
	@JsonProperty("PlayerStorages")
	val playerStorages: List<PlayerStorageStateMessage>? = null,
	@JsonProperty("PendingFriendRequestCount")
	val pendingFriendRequestCount: Int = 0,
	@JsonProperty("PushDisabledCategories")
	val pushDisabledCategories: Int = 0,
	@JsonProperty("EquippedTitle")
	val equippedTitle: Short = 0,
	@JsonProperty("WardrobeOwned")
	val wardrobeOwned: List<Int>? = null,
	@JsonProperty("WardrobeEquipped")
	val wardrobeEquipped: List<Int>? = null,
	@JsonProperty("HolidayBoosts")
	val holidayBoosts: List<HolidayActiveBoost>? = null,
	@JsonProperty("TaskQueue")
	val taskQueue: TaskQueueState? = null,
	@JsonProperty("ServerLoginTimings")
	val serverLoginTimings: ServerLoginTimings? = null,
	@JsonProperty("IsInGuild")
	val isInGuild: Boolean = false,
) : NetworkMessage()
