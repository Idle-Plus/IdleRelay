// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated

import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.packets.AbortGuildDeletionMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptCombatLobbyApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptCombatTeamInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptFriendRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptGuildApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptGuildInviteMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptRaidInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.AcceptRaidLobbyApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.AccountRestrictionsStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.AchievementUnlockedMessage
import dev.uraxys.idleclient.network.types.generated.packets.AchievementsUnlockedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ActivateItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.ActiveSalesUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ActiveTaskCancelledMessage
import dev.uraxys.idleclient.network.types.generated.packets.AdBoostEndedMessage
import dev.uraxys.idleclient.network.types.generated.packets.AdBoostReceivedMessage
import dev.uraxys.idleclient.network.types.generated.packets.AdWatchedMessage
import dev.uraxys.idleclient.network.types.generated.packets.AddItemToPlayerShopMessage
import dev.uraxys.idleclient.network.types.generated.packets.AddOrRemovePlayerFromWhiteListMessage
import dev.uraxys.idleclient.network.types.generated.packets.AmmunitionAutoEquippedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApiTokenMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApplicationToCombatLobbyResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApplicationToRaidLobbyFailedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApplicationToRaidLobbySuccessMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApplyCosmeticEffectToItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.ApplyToCombatLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.AssignCombatLoadoutToEnemyMessage
import dev.uraxys.idleclient.network.types.generated.packets.AssignCombatLoadoutToTowerFloorsMessage
import dev.uraxys.idleclient.network.types.generated.packets.AttemptToClaimGuildLeadershipMessage
import dev.uraxys.idleclient.network.types.generated.packets.AutoSortItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.BeginInvocationRitualMessage
import dev.uraxys.idleclient.network.types.generated.packets.BindOccultCollarMessage
import dev.uraxys.idleclient.network.types.generated.packets.BlockPlayerMessage
import dev.uraxys.idleclient.network.types.generated.packets.BreakGemstonesMessage
import dev.uraxys.idleclient.network.types.generated.packets.BuyExterminatingUnlockMessage
import dev.uraxys.idleclient.network.types.generated.packets.BuyOfferCreatedConfirmationMessage
import dev.uraxys.idleclient.network.types.generated.packets.CancelBuyOfferMessage
import dev.uraxys.idleclient.network.types.generated.packets.CancelFriendRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.CancelPetTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.CancelSellOfferMessage
import dev.uraxys.idleclient.network.types.generated.packets.ChatboxBlockMessage
import dev.uraxys.idleclient.network.types.generated.packets.ChatboxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ChatboxPrivateMessage
import dev.uraxys.idleclient.network.types.generated.packets.ChatboxUnblockMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimAllItemsByPlayerFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimAllItemsFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimClanMemberItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimClanQuestRewardMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimGuildLeadershipMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimItemFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimPendingClanCreditRewardsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimPlayerBankedHolidayExperiencesMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimPlayerMarketOrderItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimQuestRewardMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimRewardMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimRewardResponseMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimedAllItemsByPlayerFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimedAllItemsFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimedItemFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClaimedQuestRewardMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossDefeatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossEnemyAttackedPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossModifierStatesMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossPlayerDiedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossPlayersAttackedEnemyMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossPurchaseAllModifiersMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossPurchaseModifierMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBossPurchaseModifierPurchasedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanBuffGainsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanProductPurchasedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanQuestMemberDropReceivedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanQuestProgressMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClanUpgradePurchasedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClearAccountRestrictionsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClearAllGuildApplicationsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClearCosmeticEffectMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClientFeatureSettingsUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClientPresenceMessage
import dev.uraxys.idleclient.network.types.generated.packets.ClientReadyMessage
import dev.uraxys.idleclient.network.types.generated.packets.CofferDepositGoldMessage
import dev.uraxys.idleclient.network.types.generated.packets.CofferSacrificeItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.CofferWithdrawGoldMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectAllLootMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectAllMinigameRewardItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectLootMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectMinigameRewardItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectionLogEntryReceivedMessage
import dev.uraxys.idleclient.network.types.generated.packets.CollectionLogMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatClanEventPlayersDealtDamageMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatClanLootEventPlayersDealtDamageMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatGroupJoinResponseMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatLoadoutCreatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatLoadoutsStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.CombatTargetMessage
import dev.uraxys.idleclient.network.types.generated.packets.CompleteExterminatingAssignmentMessage
import dev.uraxys.idleclient.network.types.generated.packets.CompletePlunderTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.CompleteTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.ConfirmPhoneRegistrationMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateBuyOfferMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateCombatLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateCombatTeamMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateRaidsLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateSellOfferMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateSymbolJewelryMessage
import dev.uraxys.idleclient.network.types.generated.packets.CreateTowerPartyMessage
import dev.uraxys.idleclient.network.types.generated.packets.DailyExperienceResumeFailedMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugAddItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugClearAllUpgradeMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugClearDeviceIdsMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugClearUpgradeMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugCommandMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugCommandResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugFillInventoryWithJunkMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugIAPPurchaseMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugRegeneratDailiesMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugResetClanBossModifiers
import dev.uraxys.idleclient.network.types.generated.packets.DebugResetInventoryMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugResetRerollsMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugSetLevelMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugSetPvmStatMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugSimulateOfflineProgressionMessage
import dev.uraxys.idleclient.network.types.generated.packets.DebugStateSyncMessage
import dev.uraxys.idleclient.network.types.generated.packets.DecideNewAccountRestrictionsMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeclineCombatLobbyApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeclineFriendRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeclineGuildApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeclineGuildInviteMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeclineRaidLobbyApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeleteCombatLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.DeleteGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.DemoteGuildMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.DiscardItemFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.DiscardedItemFromWithdrawalBoxMessage
import dev.uraxys.idleclient.network.types.generated.packets.DisplayNameChangeMessage
import dev.uraxys.idleclient.network.types.generated.packets.DonateCurrencyToHolidayEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.DonateToHolidayBossMessage
import dev.uraxys.idleclient.network.types.generated.packets.DonateToHolidayBossResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.DuplicateCombatLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.EatMessage
import dev.uraxys.idleclient.network.types.generated.packets.EnchantItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.EndAFKRaidMessage
import dev.uraxys.idleclient.network.types.generated.packets.EndBossRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.EndClanEventAutoRunConfirmationMessage
import dev.uraxys.idleclient.network.types.generated.packets.EndCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.EnemyHitsPlayerMessage
import dev.uraxys.idleclient.network.types.generated.packets.EquipCombatLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.EquipItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.ErrorMessage
import dev.uraxys.idleclient.network.types.generated.packets.ExperienceModifierUpdateMessage
import dev.uraxys.idleclient.network.types.generated.packets.ExterminatingAssignmentProgressedMessage
import dev.uraxys.idleclient.network.types.generated.packets.FailPlunderTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.FailedToJoinMinigameMessage
import dev.uraxys.idleclient.network.types.generated.packets.FastEquipLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.FinalizeSteamPurchaseMessage
import dev.uraxys.idleclient.network.types.generated.packets.FriendActionResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.FriendshipUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GenericMessage
import dev.uraxys.idleclient.network.types.generated.packets.GetBestWavesMessage
import dev.uraxys.idleclient.network.types.generated.packets.GetClaimableClanMemberItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.GetCombatLoadoutsMessage
import dev.uraxys.idleclient.network.types.generated.packets.GetExterminatingAssignmentMessage
import dev.uraxys.idleclient.network.types.generated.packets.GiveExperienceMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupCombatMemberChangedProtectionMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupCombatMemberDiedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupCombatPlayerConsumeFoodMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupIronmanClanPlayerStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupIronmanClanStateUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupMemberEquipmentChangeMessage
import dev.uraxys.idleclient.network.types.generated.packets.GroupMemberStatsUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildBulletinBoardEditResponseMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildBulletinBoardInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildDeletedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildDeletionResponseMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildEventLobbyStatesMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildLeaderLeftGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberDemotedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberKickedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberLoggedInMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberLoggedOutMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberPremiumUpdatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildMemberPromotedMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildRequestRecruitmentMessageMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildRequestResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdateMinimumTotalLevelRequirementMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdatePrimaryLanguageMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdateRecruitmentMessageMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdateRecruitmentStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdateStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildUpdateTagMessage
import dev.uraxys.idleclient.network.types.generated.packets.GuildVaultMessage
import dev.uraxys.idleclient.network.types.generated.packets.HolidayBossDefeatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.HolidayBossStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.HolidayContributorsMessage
import dev.uraxys.idleclient.network.types.generated.packets.HolidayEventReceiveCurrencyDrop
import dev.uraxys.idleclient.network.types.generated.packets.HolidayEventStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.InformClientAddedItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.InformClientMuteMessage
import dev.uraxys.idleclient.network.types.generated.packets.InformClientRemovedItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.InformExistingMembersOfNewGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.InformNewMemberOfExistinGroupMembersMessage
import dev.uraxys.idleclient.network.types.generated.packets.InitialPhoneNumberRegistrationSuccessMessage
import dev.uraxys.idleclient.network.types.generated.packets.InteractWithRaidVaultItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.InvalidAuthCodeSubmittedMessage
import dev.uraxys.idleclient.network.types.generated.packets.InvalidPhoneNumberMessage
import dev.uraxys.idleclient.network.types.generated.packets.InventoryItemSwapMessage
import dev.uraxys.idleclient.network.types.generated.packets.InventorySwapItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.InviteClanToBossFightMessage
import dev.uraxys.idleclient.network.types.generated.packets.InviteClanToEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.InvitePlayerToRaidsMessage
import dev.uraxys.idleclient.network.types.generated.packets.InvitePlayersToContentMessage
import dev.uraxys.idleclient.network.types.generated.packets.ItemSpecialEffectActivatedGroupMessage
import dev.uraxys.idleclient.network.types.generated.packets.ItemSpecialEffectActivatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.JoinClanBossFightMessage
import dev.uraxys.idleclient.network.types.generated.packets.JoinClanBossFightMidRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.JoinClanEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.JoinMinigameMessage
import dev.uraxys.idleclient.network.types.generated.packets.JoinPlayerPartyMessage
import dev.uraxys.idleclient.network.types.generated.packets.KickGuildMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.KronosExtraLootTriggeredMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveClanBossFightMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveClanEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveCombatLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveMinigameMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeaveRaidLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.LeftGroupCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.LoadoutEquippedMessage
import dev.uraxys.idleclient.network.types.generated.packets.LoadoutItemsNoLongerOwnedMessage
import dev.uraxys.idleclient.network.types.generated.packets.LobbySettingsStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.LoginDataMessage
import dev.uraxys.idleclient.network.types.generated.packets.ManualCombatEatMessage
import dev.uraxys.idleclient.network.types.generated.packets.MarkRaidMemberReadyMessage
import dev.uraxys.idleclient.network.types.generated.packets.MilestoneNotificationMessage
import dev.uraxys.idleclient.network.types.generated.packets.MinigameEndedMessage
import dev.uraxys.idleclient.network.types.generated.packets.MinigameStartInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.MoveVaultItemBetweenTiersMessage
import dev.uraxys.idleclient.network.types.generated.packets.NotifyCancelServerUpdateMessage
import dev.uraxys.idleclient.network.types.generated.packets.NotifyServerUpdateMessage
import dev.uraxys.idleclient.network.types.generated.packets.OfferMinigameEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.OpenItemResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.OpenRaidLobbyToOtherPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.OpenUpCombatLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.PartyJoinRefusedMessage
import dev.uraxys.idleclient.network.types.generated.packets.PauseAdBoostToggleMessage
import dev.uraxys.idleclient.network.types.generated.packets.PetCompletedTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerAchievementsMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerActivityUpdateMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerHitsEnemyMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerJoinedClanBossFightMidRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerJoinedGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerJoinedMinigameMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerJoinedRaidMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerLeftCombatLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerLeftGroupCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerLeftGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerLeftMinigameMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerMarketCollectAllOffersMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerMarketItemBuyLimitStatus
import dev.uraxys.idleclient.network.types.generated.packets.PlayerMarketOfferItemsClaimedMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerMarketOrdersMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerMinigameStartMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerNotificationMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerRenameRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerRenameResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerShopItemGotPurchasedMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageDepositAllMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageReorderMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageSetEnabledMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageTransferMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerStorageWithdrawAllMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayerUpgradedItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.PlayersOnlineStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.PotionEffectActiveMessage
import dev.uraxys.idleclient.network.types.generated.packets.ProgressTutorialMessage
import dev.uraxys.idleclient.network.types.generated.packets.PromoCodeResultMessage
import dev.uraxys.idleclient.network.types.generated.packets.PromoteGuildMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchaseClanUpgradeMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchaseGuildHouseMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchaseHolidayCurrencyMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchaseHouseMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchasePlayerShopItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchasePlayerShopItemResponseMessage
import dev.uraxys.idleclient.network.types.generated.packets.PurchaseShopItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.PvmStatsMessage
import dev.uraxys.idleclient.network.types.generated.packets.QuestBonusProgressMessage
import dev.uraxys.idleclient.network.types.generated.packets.QuestCompletedMessage
import dev.uraxys.idleclient.network.types.generated.packets.QuitTutorialMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidAddAndRemoveItemFromVaultMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidAddLootToVaultMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidAggregatedEnemyAttackMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidCitadelHitEnemyMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidDeclineInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidEndRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidEnemyAttackPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidEnemyHitCitadelMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidLobbyApplicationReceivedMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPartyDefeatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPartyStartCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerAttackEnemyMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerCompletedTasWithCostsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerCompletedTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerEndPrepActivityMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerEndedPrepActivityMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerEquippedItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerFailedToStartTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerRefinedWeaponMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerResourcesForTaskRanOutMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerStartPrepActivityMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerStartedPrepActivityMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerStatsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidPlayerUnequippedItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidVaultItemAddFailedMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidWaveChangedMessage
import dev.uraxys.idleclient.network.types.generated.packets.RaidsLobbyCreationFailedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReadMultipleEnchantmentScrollsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReadyForCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiptValidatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveApplicationToCombatLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveBlockedPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveChestLootMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveChestMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveClanRenamedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveCombatGroupMemberProfileMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveCombatTeamInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveExterminatingAssignmentMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveFriendRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveFriendsListMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveGuildApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveGuildInviteMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveGuildStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveItemWithdrawalBoxInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveMemberProfileMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveMultipleChestLootMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveOpenCombatLobbiesByZoneMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveOpenReckoningOfTheGodsLobbiesMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceivePetsInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceivePlayerRenamedMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveQuestsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveRaidRollMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveReimbursementsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveSkillingTicketMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReceiveWithdrawableItemsFromPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.RecentlyDiedToClanBossMessage
import dev.uraxys.idleclient.network.types.generated.packets.RecruitmentRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.RecruitmentStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.RedeemPromoCodeMessage
import dev.uraxys.idleclient.network.types.generated.packets.RegisterPhoneNumberMessage
import dev.uraxys.idleclient.network.types.generated.packets.RegisterPushTokenMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemoveClanBuffMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemoveFriendMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemoveGuildApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemoveGuildInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemoveItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemovePlaceholderMessage
import dev.uraxys.idleclient.network.types.generated.packets.RemovePlayerShopItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReportClientUiEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.ReportStoreCurrencyMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestAccountDeletionMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestApiTokenMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestAuthenticationStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestBlockedPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestClanBossInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestClanBuffGainsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestClanPvmStats
import dev.uraxys.idleclient.network.types.generated.packets.RequestCollectionLogMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestCombatGroupMemberProfileMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestCrossServerPlayerActivityMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestEndClanEventAutoRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestFriendsListMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestGuildBulletinInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestGuildPageInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestGuildVaultMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestHolidayBossStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestHolidayContributorsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestHolidayEventStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestItemWithdrawalBoxInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestKickBlockCombatGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestKickBlockRaidGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestKickCombatGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestKickRaidGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestMemberProfileMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestMinigameStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestOpenCombatLobbiesByZoneMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestOpenReckoningOfTheGodsLobbiesMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestPendingClanCreditRewardsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestPetsInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestPlayerAchievementsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestPlayerMarketOrdersMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestPvmStatsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestQuestRerollMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestQuestsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestRaidPlayerStatsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestReimbursementsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestTaskLoadoutsMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestTopHolidayDonorsStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestTwoFactorAuthenticationCodeFromClientMessage
import dev.uraxys.idleclient.network.types.generated.packets.RequestWithdrawableItemsFromPlayersMessage
import dev.uraxys.idleclient.network.types.generated.packets.RerollClanQuestMessage
import dev.uraxys.idleclient.network.types.generated.packets.ResponseKickCombatGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.ResponseKickRaidGroupMemberMessage
import dev.uraxys.idleclient.network.types.generated.packets.ResponseMinigameStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.ResponseQuestRerollMessage
import dev.uraxys.idleclient.network.types.generated.packets.SaveLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.SelectGameModeMessage
import dev.uraxys.idleclient.network.types.generated.packets.SellItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.SellItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.SellOfferCreatedConfirmationMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendApplicationToRaidLobbyMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendAuthenticationStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendCombatTeamInvitationMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendEmojiMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendFriendRequestMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendGuildApplicationMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendGuildInviteMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendItemToGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendItemToPlayerMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendItemsToGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendItemsToPlayerMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.SendTaskLoadoutsMessage
import dev.uraxys.idleclient.network.types.generated.packets.ServerUpdateInfoMessage
import dev.uraxys.idleclient.network.types.generated.packets.SessionTicketMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetAttackTypeDefenseMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetAutoEatPercentageMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetAutoSellCombatItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetChatboxChannelConfigurationMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetCombatLoadoutSlotMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetCombatPositionMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetCombatTargetMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetFoodSettingsGroupCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetGuildGoldAccessTierMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetGuildVaultAccessTierMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetPlayerSettingMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetPlayerTitleMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetPushCategoriesMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetTaskLoadoutMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetTowerFloorFocusRulesMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetUpgradeUsageMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetUseConsumablesMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetWardrobeEquippedMessage
import dev.uraxys.idleclient.network.types.generated.packets.SetupRaidBagMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartAFKRaidMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartClanBossFightMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartClanEventMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartCombatMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartPetTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartQuestMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartRaidMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartRaidPhaseMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartTaskMessage
import dev.uraxys.idleclient.network.types.generated.packets.StartTowerRunMessage
import dev.uraxys.idleclient.network.types.generated.packets.SuspiciousUserMessage
import dev.uraxys.idleclient.network.types.generated.packets.TaskModifiersMessage
import dev.uraxys.idleclient.network.types.generated.packets.TaskQueueActionMessage
import dev.uraxys.idleclient.network.types.generated.packets.TaskQueueStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.TaskStartedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TogglePlayerSettingMessage
import dev.uraxys.idleclient.network.types.generated.packets.TopHolidayDonorsStatusMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerBossChestMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerClanDropMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerEnemyRoundMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerFloorClearedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerFloorStartedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerLobbySelectionMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerPartyCreatedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerRefusedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerRunEndedMessage
import dev.uraxys.idleclient.network.types.generated.packets.TowerRunStartedMessage
import dev.uraxys.idleclient.network.types.generated.packets.UnblockPlayerMessage
import dev.uraxys.idleclient.network.types.generated.packets.UnequipItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.UnlockUntradeablePremiumTokenMessage
import dev.uraxys.idleclient.network.types.generated.packets.UnregisterPushTokenMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpdateCombatStyleMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpdateConfigsMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpdateGuildVaultAccessMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpdatePlayerMarketOfferMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpgradeEquippedPetMessage
import dev.uraxys.idleclient.network.types.generated.packets.UpgradeWeaponMessage
import dev.uraxys.idleclient.network.types.generated.packets.UseBossKeyMessage
import dev.uraxys.idleclient.network.types.generated.packets.UseConsumablesStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.ValidateGoogleReceiptMessage
import dev.uraxys.idleclient.network.types.generated.packets.ValidateiOSReceiptMessage
import dev.uraxys.idleclient.network.types.generated.packets.VerifyAccountMessage
import dev.uraxys.idleclient.network.types.generated.packets.VerifyTwoFactorAuthenticationCodeMessage
import dev.uraxys.idleclient.network.types.generated.packets.WardrobeItemsReceivedMessage
import dev.uraxys.idleclient.network.types.generated.packets.WardrobeStateMessage
import dev.uraxys.idleclient.network.types.generated.packets.WithdrawItemFromGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.WithdrawLeaverDepositItemMessage
import dev.uraxys.idleclient.network.types.generated.packets.WithdrawMultipleItemsFromGuildMessage
import dev.uraxys.idleclient.network.types.generated.packets.WithdrawMultipleLeaverDepositItemsMessage
import dev.uraxys.idleclient.network.types.generated.packets.YoinkUpgradeProcMessage

object PacketRegistry {
	/**
	 * Packet id to the class of the packet.
	 */
	val PACKETS: Map<Int, Class<out NetworkMessage>> = mapOf(
		GamePacket.LoginDataMessage.id to LoginDataMessage::class.java,
		GamePacket.SessionTicketMessage.id to SessionTicketMessage::class.java,
		GamePacket.StartTaskMessage.id to StartTaskMessage::class.java,
		GamePacket.CompleteTaskMessage.id to CompleteTaskMessage::class.java,
		GamePacket.ErrorMessage.id to ErrorMessage::class.java,
		GamePacket.SellItemMessage.id to SellItemMessage::class.java,
		GamePacket.ChatboxMessage.id to ChatboxMessage::class.java,
		GamePacket.ChatboxPrivateMessage.id to ChatboxPrivateMessage::class.java,
		GamePacket.ChatBlockMessage.id to ChatboxBlockMessage::class.java,
		GamePacket.ChatUnblockMessage.id to ChatboxUnblockMessage::class.java,
		GamePacket.PurchaseHouseMessage.id to PurchaseHouseMessage::class.java,
		GamePacket.EquipItemMessage.id to EquipItemMessage::class.java,
		GamePacket.UnequipItemMessage.id to UnequipItemMessage::class.java,
		GamePacket.StartCombatMessage.id to StartCombatMessage::class.java,
		GamePacket.PlayerHitsEnemyMessage.id to PlayerHitsEnemyMessage::class.java,
		GamePacket.EnemyHitsPlayerMessage.id to EnemyHitsPlayerMessage::class.java,
		GamePacket.EndCombatMessage.id to EndCombatMessage::class.java,
		GamePacket.CollectLootMessage.id to CollectLootMessage::class.java,
		GamePacket.CollectAllLootMessage.id to CollectAllLootMessage::class.java,
		GamePacket.EatMessage.id to EatMessage::class.java,
		GamePacket.CreateCombatTeamMessage.id to CreateCombatTeamMessage::class.java,
		GamePacket.SendCombatTeamInvitationMessage.id to SendCombatTeamInvitationMessage::class.java,
		GamePacket.ReceiveCombatTeamInvitationMessage.id to ReceiveCombatTeamInvitationMessage::class.java,
		GamePacket.AcceptCombatTeamInvitationMessage.id to AcceptCombatTeamInvitationMessage::class.java,
		GamePacket.InformNewMemberOfExistinGroupMembersMessage.id to InformNewMemberOfExistinGroupMembersMessage::class.java,
		GamePacket.InformExistingMembersOfNewGroupMemberMessage.id to InformExistingMembersOfNewGroupMemberMessage::class.java,
		GamePacket.LeaveCombatLobbyMessage.id to LeaveCombatLobbyMessage::class.java,
		GamePacket.SetFoodSettingsGroupCombatMessage.id to SetFoodSettingsGroupCombatMessage::class.java,
		GamePacket.PlayerLeftCombatLobbyMessage.id to PlayerLeftCombatLobbyMessage::class.java,
		GamePacket.ReadyForCombatMessage.id to ReadyForCombatMessage::class.java,
		GamePacket.CreateGuildMessage.id to CreateGuildMessage::class.java,
		GamePacket.SendGuildApplicationMessage.id to SendGuildApplicationMessage::class.java,
		GamePacket.ReceiveGuildApplicationMessage.id to ReceiveGuildApplicationMessage::class.java,
		GamePacket.SendGuildInviteMessage.id to SendGuildInviteMessage::class.java,
		GamePacket.ReceiveGuildInviteMessage.id to ReceiveGuildInviteMessage::class.java,
		GamePacket.AcceptGuildInviteMessage.id to AcceptGuildInviteMessage::class.java,
		GamePacket.PlayerJoinedGuildMessage.id to PlayerJoinedGuildMessage::class.java,
		GamePacket.AcceptGuildApplicationMessage.id to AcceptGuildApplicationMessage::class.java,
		GamePacket.DeclineGuildApplicationMessage.id to DeclineGuildApplicationMessage::class.java,
		GamePacket.GuildRequestResultMessage.id to GuildRequestResultMessage::class.java,
		GamePacket.GuildMemberLoggedInMessage.id to GuildMemberLoggedInMessage::class.java,
		GamePacket.GuildMemberLoggedOutMessage.id to GuildMemberLoggedOutMessage::class.java,
		GamePacket.RemoveGuildApplicationMessage.id to RemoveGuildApplicationMessage::class.java,
		GamePacket.RemoveGuildInvitationMessage.id to RemoveGuildInvitationMessage::class.java,
		GamePacket.LeaveGuildMessage.id to LeaveGuildMessage::class.java,
		GamePacket.DeleteGuildMessage.id to DeleteGuildMessage::class.java,
		GamePacket.PlayerLeftGuildMessage.id to PlayerLeftGuildMessage::class.java,
		GamePacket.GuildDeletedMessage.id to GuildDeletedMessage::class.java,
		GamePacket.KickGuildMemberMessage.id to KickGuildMemberMessage::class.java,
		GamePacket.GuildMemberKickedMessage.id to GuildMemberKickedMessage::class.java,
		GamePacket.PromoteGuildMemberMessage.id to PromoteGuildMemberMessage::class.java,
		GamePacket.GuildMemberPromotedMessage.id to GuildMemberPromotedMessage::class.java,
		GamePacket.DemoteGuildMemberMessage.id to DemoteGuildMemberMessage::class.java,
		GamePacket.GuildMemberDemotedMessage.id to GuildMemberDemotedMessage::class.java,
		GamePacket.DeclineGuildInviteMessage.id to DeclineGuildInviteMessage::class.java,
		GamePacket.RequestMemberProfileMessage.id to RequestMemberProfileMessage::class.java,
		GamePacket.ReceiveMemberProfileMessage.id to ReceiveMemberProfileMessage::class.java,
		GamePacket.RequestGuildPageInfoMessage.id to RequestGuildPageInfoMessage::class.java,
		GamePacket.ReceiveGuildStateMessage.id to ReceiveGuildStateMessage::class.java,
		GamePacket.SendItemToGuildMessage.id to SendItemToGuildMessage::class.java,
		GamePacket.WithdrawItemFromGuildMessage.id to WithdrawItemFromGuildMessage::class.java,
		GamePacket.UpdateGuildVaultAccessMessage.id to UpdateGuildVaultAccessMessage::class.java,
		GamePacket.PurchaseGuildHouseMessage.id to PurchaseGuildHouseMessage::class.java,
		GamePacket.DebugAddItemMessage.id to DebugAddItemMessage::class.java,
		GamePacket.DebugSetLevelMessage.id to DebugSetLevelMessage::class.java,
		GamePacket.InventoryItemSwapMessage.id to InventoryItemSwapMessage::class.java,
		GamePacket.VerifyAccountMessage.id to VerifyAccountMessage::class.java,
		GamePacket.PurchaseShopItemMessage.id to PurchaseShopItemMessage::class.java,
		GamePacket.SendEmojiMessage.id to SendEmojiMessage::class.java,
		GamePacket.GroupMemberStatsUpdatedMessage.id to GroupMemberStatsUpdatedMessage::class.java,
		GamePacket.GroupMemberEquipmentChangeMessage.id to GroupMemberEquipmentChangeMessage::class.java,
		GamePacket.UpdateCombatStyleMessage.id to UpdateCombatStyleMessage::class.java,
		GamePacket.UpgradeWeaponMessage.id to UpgradeWeaponMessage::class.java,
		GamePacket.ManualCombatEatMessage.id to ManualCombatEatMessage::class.java,
		GamePacket.UseBossKeyMessage.id to UseBossKeyMessage::class.java,
		GamePacket.CombatGroupJoinResponseMessage.id to CombatGroupJoinResponseMessage::class.java,
		GamePacket.CompletePlunderTaskMessage.id to CompletePlunderTaskMessage::class.java,
		GamePacket.FailPlunderTaskMessage.id to FailPlunderTaskMessage::class.java,
		GamePacket.ValidateGoogleReceipt.id to ValidateGoogleReceiptMessage::class.java,
		GamePacket.ReceiptValidatedMessage.id to ReceiptValidatedMessage::class.java,
		GamePacket.ActivateItemMessage.id to ActivateItemMessage::class.java,
		GamePacket.GuildMemberPremiumUpdatedMessage.id to GuildMemberPremiumUpdatedMessage::class.java,
		GamePacket.AddItemToPlayerShopMessage.id to AddItemToPlayerShopMessage::class.java,
		GamePacket.PurchasePlayerShopItemMessage.id to PurchasePlayerShopItemMessage::class.java,
		GamePacket.PurchasePlayerShopItemResponseMessage.id to PurchasePlayerShopItemResponseMessage::class.java,
		GamePacket.PlayerShopItemGotPurchasedMessage.id to PlayerShopItemGotPurchasedMessage::class.java,
		GamePacket.RemovePlayerShopItemMessage.id to RemovePlayerShopItemMessage::class.java,
		GamePacket.NotifyServerUpdateMessage.id to NotifyServerUpdateMessage::class.java,
		GamePacket.NotifyCancelServerUpdateMessage.id to NotifyCancelServerUpdateMessage::class.java,
		GamePacket.InformClientAddedItemMessage.id to InformClientAddedItemMessage::class.java,
		GamePacket.InformClientRemovedItemMessage.id to InformClientRemovedItemMessage::class.java,
		GamePacket.InformClientMuteMessage.id to InformClientMuteMessage::class.java,
		GamePacket.ProgressTutorialMessage.id to ProgressTutorialMessage::class.java,
		GamePacket.QuitTutorialMessage.id to QuitTutorialMessage::class.java,
		GamePacket.TogglePlayerSettingMessage.id to TogglePlayerSettingMessage::class.java,
		GamePacket.SetPlayerSettingMessage.id to SetPlayerSettingMessage::class.java,
		GamePacket.PlayerUpgradedItemMessage.id to PlayerUpgradedItemMessage::class.java,
		GamePacket.EnchantItemMessage.id to EnchantItemMessage::class.java,
		GamePacket.ReceiveChestMessage.id to ReceiveChestMessage::class.java,
		GamePacket.ReceiveChestLootMessage.id to ReceiveChestLootMessage::class.java,
		GamePacket.JoinMinigameMessage.id to JoinMinigameMessage::class.java,
		GamePacket.LeaveMinigameMessage.id to LeaveMinigameMessage::class.java,
		GamePacket.OfferMinigameEventMessage.id to OfferMinigameEventMessage::class.java,
		GamePacket.PlayerJoinedMinigameMessage.id to PlayerJoinedMinigameMessage::class.java,
		GamePacket.PlayerMinigameStartMessage.id to PlayerMinigameStartMessage::class.java,
		GamePacket.MinigameEndedMessage.id to MinigameEndedMessage::class.java,
		GamePacket.CollectMinigameRewardItemMessage.id to CollectMinigameRewardItemMessage::class.java,
		GamePacket.CollectAllMinigameRewardItemsMessage.id to CollectAllMinigameRewardItemsMessage::class.java,
		GamePacket.FailedToJoinMinigameMessage.id to FailedToJoinMinigameMessage::class.java,
		GamePacket.FinalizeSteamPurchaseMessage.id to FinalizeSteamPurchaseMessage::class.java,
		GamePacket.MinigameStartInfoMessage.id to MinigameStartInfoMessage::class.java,
		GamePacket.ReceiveMultipleChestLootMessage.id to ReceiveMultipleChestLootMessage::class.java,
		GamePacket.AdWatchedMessage.id to AdWatchedMessage::class.java,
		GamePacket.AdBoostReceivedMessage.id to AdBoostReceivedMessage::class.java,
		GamePacket.ApplyCosmeticEffectToItemMessage.id to ApplyCosmeticEffectToItemMessage::class.java,
		GamePacket.GuildLeaderLeftGuildMessage.id to GuildLeaderLeftGuildMessage::class.java,
		GamePacket.PurchaseClanUpgradeMessage.id to PurchaseClanUpgradeMessage::class.java,
		GamePacket.ClanUpgradePurchasedMessage.id to ClanUpgradePurchasedMessage::class.java,
		GamePacket.ClanProductPurchasedMessage.id to ClanProductPurchasedMessage::class.java,
		GamePacket.PotionEffectActiveMessage.id to PotionEffectActiveMessage::class.java,
		GamePacket.PlayerLeftMinigameMessage.id to PlayerLeftMinigameMessage::class.java,
		GamePacket.ItemSpecialEffectActivatedMessage.id to ItemSpecialEffectActivatedMessage::class.java,
		GamePacket.ItemSpecialEffectActivatedGroupMessage.id to ItemSpecialEffectActivatedGroupMessage::class.java,
		GamePacket.ClearAllGuildApplicationsMessage.id to ClearAllGuildApplicationsMessage::class.java,
		GamePacket.GroupCombatPlayerConsumeFoodMessage.id to GroupCombatPlayerConsumeFoodMessage::class.java,
		GamePacket.GroupCombatMemberDiedMessage.id to GroupCombatMemberDiedMessage::class.java,
		GamePacket.DisplayNameChangeMessage.id to DisplayNameChangeMessage::class.java,
		GamePacket.UnlockUntradeablePremiumTokenMessage.id to UnlockUntradeablePremiumTokenMessage::class.java,
		GamePacket.PlayerLeftGroupCombatMessage.id to PlayerLeftGroupCombatMessage::class.java,
		GamePacket.SendItemToPlayerMessage.id to SendItemToPlayerMessage::class.java,
		GamePacket.AddOrRemovePlayerFromWhiteList.id to AddOrRemovePlayerFromWhiteListMessage::class.java,
		GamePacket.RemoveItemMessage.id to RemoveItemMessage::class.java,
		GamePacket.EndBossRunMessage.id to EndBossRunMessage::class.java,
		GamePacket.ValidateiOSReceipt.id to ValidateiOSReceiptMessage::class.java,
		GamePacket.CreateRaidsLobbyMessage.id to CreateRaidsLobbyMessage::class.java,
		GamePacket.InvitePlayerToRaidsMessage.id to InvitePlayerToRaidsMessage::class.java,
		GamePacket.MarkRaidMemberReadyMessage.id to MarkRaidMemberReadyMessage::class.java,
		GamePacket.StartRaidPhaseMessage.id to StartRaidPhaseMessage::class.java,
		GamePacket.AcceptRaidInvitationMessage.id to AcceptRaidInvitationMessage::class.java,
		GamePacket.LeaveRaidLobbyMessage.id to LeaveRaidLobbyMessage::class.java,
		GamePacket.PlayerJoinedRaidMessage.id to PlayerJoinedRaidMessage::class.java,
		GamePacket.InteractWithRaidVaultItemMessage.id to InteractWithRaidVaultItemMessage::class.java,
		GamePacket.RaidPlayerEquippedItemMessage.id to RaidPlayerEquippedItemMessage::class.java,
		GamePacket.RaidPlayerUnequippedItemMessage.id to RaidPlayerUnequippedItemMessage::class.java,
		GamePacket.RaidPlayerStartPrepActivityMessage.id to RaidPlayerStartPrepActivityMessage::class.java,
		GamePacket.RaidAddLootToVaultMessage.id to RaidAddLootToVaultMessage::class.java,
		GamePacket.RaidPlayerStartedPrepActivity.id to RaidPlayerStartedPrepActivityMessage::class.java,
		GamePacket.RaidPlayerEndPrepActivityMessage.id to RaidPlayerEndPrepActivityMessage::class.java,
		GamePacket.RaidPlayerEndedPrepActivityMessage.id to RaidPlayerEndedPrepActivityMessage::class.java,
		GamePacket.RaidPlayerFailedToStartTaskMessage.id to RaidPlayerFailedToStartTaskMessage::class.java,
		GamePacket.RaidPlayerResourcesForTaskRanOutMessage.id to RaidPlayerResourcesForTaskRanOutMessage::class.java,
		GamePacket.RaidAddAndRemoveItemFromVaultMessage.id to RaidAddAndRemoveItemFromVaultMessage::class.java,
		GamePacket.RaidPartyDefeatedMessage.id to RaidPartyDefeatedMessage::class.java,
		GamePacket.RaidPartyStartCombatMessage.id to RaidPartyStartCombatMessage::class.java,
		GamePacket.RaidEnemyAttackPlayersMessage.id to RaidEnemyAttackPlayersMessage::class.java,
		GamePacket.RaidPlayerAttackEnemyMessage.id to RaidPlayerAttackEnemyMessage::class.java,
		GamePacket.StartRaidMessage.id to StartRaidMessage::class.java,
		GamePacket.RaidPlayerCompletedTaskMessage.id to RaidPlayerCompletedTaskMessage::class.java,
		GamePacket.RaidPlayerRefinedWeaponMessage.id to RaidPlayerRefinedWeaponMessage::class.java,
		GamePacket.RaidPlayerCompletedTasWithCostsMessage.id to RaidPlayerCompletedTasWithCostsMessage::class.java,
		GamePacket.RaidEndRunMessage.id to RaidEndRunMessage::class.java,
		GamePacket.RaidsLobbyCreationFailedMessage.id to RaidsLobbyCreationFailedMessage::class.java,
		GamePacket.RequestPvmStatsMessage.id to RequestPvmStatsMessage::class.java,
		GamePacket.PvmStatsMessage.id to PvmStatsMessage::class.java,
		GamePacket.RequestRaidPlayerStatsMessage.id to RequestRaidPlayerStatsMessage::class.java,
		GamePacket.RaidPlayerStatsMessage.id to RaidPlayerStatsMessage::class.java,
		GamePacket.RaidDeclineInvitationMessage.id to RaidDeclineInvitationMessage::class.java,
		GamePacket.AttemptToClaimGuildLeadershipMessage.id to AttemptToClaimGuildLeadershipMessage::class.java,
		GamePacket.ClaimGuildLeadershipMessage.id to ClaimGuildLeadershipMessage::class.java,
		GamePacket.ClearCosmeticEffectMessage.id to ClearCosmeticEffectMessage::class.java,
		GamePacket.DebugIAPPurchaseMessage.id to DebugIAPPurchaseMessage::class.java,
		GamePacket.SelectGameModeMessage.id to SelectGameModeMessage::class.java,
		GamePacket.ReadMultipleEnchantmentScrollsMessage.id to ReadMultipleEnchantmentScrollsMessage::class.java,
		GamePacket.BreakGemstonesMessage.id to BreakGemstonesMessage::class.java,
		GamePacket.InviteClanToEventMessage.id to InviteClanToEventMessage::class.java,
		GamePacket.JoinClanEventMessage.id to JoinClanEventMessage::class.java,
		GamePacket.StartClanEventMessage.id to StartClanEventMessage::class.java,
		GamePacket.LeaveClanEventMessage.id to LeaveClanEventMessage::class.java,
		GamePacket.RequestGuildBulletinInfoMessage.id to RequestGuildBulletinInfoMessage::class.java,
		GamePacket.GuildBulletinBoardInfoMessage.id to GuildBulletinBoardInfoMessage::class.java,
		GamePacket.GuildBulletinBoardEditResponseMessage.id to GuildBulletinBoardEditResponseMessage::class.java,
		GamePacket.TaskStartedMessage.id to TaskStartedMessage::class.java,
		GamePacket.ActiveTaskCancelledMessage.id to ActiveTaskCancelledMessage::class.java,
		GamePacket.DebugSimulateOfflineProgressionMessage.id to DebugSimulateOfflineProgressionMessage::class.java,
		GamePacket.DonateCurrencyToHolidayEventMessage.id to DonateCurrencyToHolidayEventMessage::class.java,
		GamePacket.RequestHolidayEventStatusMessage.id to RequestHolidayEventStatusMessage::class.java,
		GamePacket.HolidayEventStatusMessage.id to HolidayEventStatusMessage::class.java,
		GamePacket.ClaimPlayerBankedHolidayExperiencesMessage.id to ClaimPlayerBankedHolidayExperiencesMessage::class.java,
		GamePacket.PurchaseHolidayCurrencyMessage.id to PurchaseHolidayCurrencyMessage::class.java,
		GamePacket.RequestTopHolidayDonorsStatusMessage.id to RequestTopHolidayDonorsStatusMessage::class.java,
		GamePacket.TopHolidayDonorsStatusMessage.id to TopHolidayDonorsStatusMessage::class.java,
		GamePacket.RequestLoadoutMessage.id to RequestLoadoutMessage::class.java,
		GamePacket.SendLoadoutMessage.id to SendLoadoutMessage::class.java,
		GamePacket.SaveLoadoutMessage.id to SaveLoadoutMessage::class.java,
		GamePacket.FastEquipLoadoutMessage.id to FastEquipLoadoutMessage::class.java,
		GamePacket.LoadoutEquippedMessage.id to LoadoutEquippedMessage::class.java,
		GamePacket.LoadoutItemsNoLongerOwnedMessage.id to LoadoutItemsNoLongerOwnedMessage::class.java,
		GamePacket.SetTaskLoadoutMessage.id to SetTaskLoadoutMessage::class.java,
		GamePacket.RequestTaskLoadoutsMessage.id to RequestTaskLoadoutsMessage::class.java,
		GamePacket.SendTaskLoadoutsMessage.id to SendTaskLoadoutsMessage::class.java,
		GamePacket.RequestEndClanEventAutoRunMessage.id to RequestEndClanEventAutoRunMessage::class.java,
		GamePacket.EndClanEventAutoRunConfirmationMessage.id to EndClanEventAutoRunConfirmationMessage::class.java,
		GamePacket.GuildUpdateRecruitmentStateMessage.id to GuildUpdateRecruitmentStateMessage::class.java,
		GamePacket.GuildUpdateStatusMessage.id to GuildUpdateStatusMessage::class.java,
		GamePacket.GuildUpdatePrimaryLanguageMessage.id to GuildUpdatePrimaryLanguageMessage::class.java,
		GamePacket.GuildUpdateRecruitmentMessageMessage.id to GuildUpdateRecruitmentMessageMessage::class.java,
		GamePacket.GuildUpdateMinimumTotalLevelRequirementMessage.id to GuildUpdateMinimumTotalLevelRequirementMessage::class.java,
		GamePacket.GuildRequestRecruitmentMessageMessage.id to GuildRequestRecruitmentMessageMessage::class.java,
		GamePacket.RequestGuildVaultMessage.id to RequestGuildVaultMessage::class.java,
		GamePacket.GuildVaultMessage.id to GuildVaultMessage::class.java,
		GamePacket.SetChatboxChannelConfigurationMessage.id to SetChatboxChannelConfigurationMessage::class.java,
		GamePacket.AutoSortItemsMessage.id to AutoSortItemsMessage::class.java,
		GamePacket.CreateSymbolJewelryMessage.id to CreateSymbolJewelryMessage::class.java,
		GamePacket.SetAttackTypeDefenseMessage.id to SetAttackTypeDefenseMessage::class.java,
		GamePacket.GroupCombatMemberChangedProtectionMessage.id to GroupCombatMemberChangedProtectionMessage::class.java,
		GamePacket.CombatClanEventPlayersDealtDamageMessage.id to CombatClanEventPlayersDealtDamageMessage::class.java,
		GamePacket.CombatClanLootEventPlayersDealtDamageMessage.id to CombatClanLootEventPlayersDealtDamageMessage::class.java,
		GamePacket.KronosExtraLootTriggeredMessage.id to KronosExtraLootTriggeredMessage::class.java,
		GamePacket.SuspiciousUserMessage.id to SuspiciousUserMessage::class.java,
		GamePacket.YoinkUpgradeProcMessage.id to YoinkUpgradeProcMessage::class.java,
		GamePacket.RegisterPhoneNumberMessage.id to RegisterPhoneNumberMessage::class.java,
		GamePacket.ConfirmPhoneRegistrationMessage.id to ConfirmPhoneRegistrationMessage::class.java,
		GamePacket.VerifyTwoFactorAuthenticationCodeMessage.id to VerifyTwoFactorAuthenticationCodeMessage::class.java,
		GamePacket.RequestAuthenticationStateMessage.id to RequestAuthenticationStateMessage::class.java,
		GamePacket.SendAuthenticationStateMessage.id to SendAuthenticationStateMessage::class.java,
		GamePacket.InvalidAuthCodeSubmittedMessage.id to InvalidAuthCodeSubmittedMessage::class.java,
		GamePacket.RequestTwoFactorAuthenticationCodeFromClientMessage.id to RequestTwoFactorAuthenticationCodeFromClientMessage::class.java,
		GamePacket.DebugClearDeviceIdsMessage.id to DebugClearDeviceIdsMessage::class.java,
		GamePacket.InvalidPhoneNumberMessage.id to InvalidPhoneNumberMessage::class.java,
		GamePacket.InitialPhoneNumberRegistrationSuccessMessage.id to InitialPhoneNumberRegistrationSuccessMessage::class.java,
		GamePacket.RequestOpenReckoningOfTheGodsLobbiesMessage.id to RequestOpenReckoningOfTheGodsLobbiesMessage::class.java,
		GamePacket.ReceiveOpenReckoningOfTheGodsLobbiesMessage.id to ReceiveOpenReckoningOfTheGodsLobbiesMessage::class.java,
		GamePacket.SendApplicationToRaidLobbyMessage.id to SendApplicationToRaidLobbyMessage::class.java,
		GamePacket.ApplicationToRaidLobbyFailedMessage.id to ApplicationToRaidLobbyFailedMessage::class.java,
		GamePacket.ApplicationToRaidLobbySuccessMessage.id to ApplicationToRaidLobbySuccessMessage::class.java,
		GamePacket.RaidLobbyApplicationReceivedMessage.id to RaidLobbyApplicationReceivedMessage::class.java,
		GamePacket.AcceptRaidLobbyApplicationMessage.id to AcceptRaidLobbyApplicationMessage::class.java,
		GamePacket.OpenRaidLobbyToOtherPlayersMessage.id to OpenRaidLobbyToOtherPlayersMessage::class.java,
		GamePacket.RequestOpenCombatLobbiesByZoneMessage.id to RequestOpenCombatLobbiesByZoneMessage::class.java,
		GamePacket.ReceiveOpenCombatLobbiesByZoneMessage.id to ReceiveOpenCombatLobbiesByZoneMessage::class.java,
		GamePacket.OpenUpCombatLobbyMessage.id to OpenUpCombatLobbyMessage::class.java,
		GamePacket.ApplyToCombatLobbyMessage.id to ApplyToCombatLobbyMessage::class.java,
		GamePacket.ApplicationToCombatLobbyResultMessage.id to ApplicationToCombatLobbyResultMessage::class.java,
		GamePacket.AcceptCombatLobbyApplicationMessage.id to AcceptCombatLobbyApplicationMessage::class.java,
		GamePacket.ReceiveApplicationToCombatLobbyMessage.id to ReceiveApplicationToCombatLobbyMessage::class.java,
		GamePacket.RequestCombatGroupMemberProfileMessage.id to RequestCombatGroupMemberProfileMessage::class.java,
		GamePacket.ReceiveCombatGroupMemberProfileMessage.id to ReceiveCombatGroupMemberProfileMessage::class.java,
		GamePacket.RequestKickCombatGroupMemberMessage.id to RequestKickCombatGroupMemberMessage::class.java,
		GamePacket.ResponseKickCombatGroupMemberMessage.id to ResponseKickCombatGroupMemberMessage::class.java,
		GamePacket.RequestKickBlockCombatGroupMemberMessage.id to RequestKickBlockCombatGroupMemberMessage::class.java,
		GamePacket.RequestKickRaidGroupMemberMessage.id to RequestKickRaidGroupMemberMessage::class.java,
		GamePacket.ResponseKickRaidGroupMemberMessage.id to ResponseKickRaidGroupMemberMessage::class.java,
		GamePacket.RequestKickBlockRaidGroupMemberMessage.id to RequestKickBlockRaidGroupMemberMessage::class.java,
		GamePacket.DeclineRaidLobbyApplicationMessage.id to DeclineRaidLobbyApplicationMessage::class.java,
		GamePacket.DeclineCombatLobbyApplicationMessage.id to DeclineCombatLobbyApplicationMessage::class.java,
		GamePacket.GuildDeletionResponseMessage.id to GuildDeletionResponseMessage::class.java,
		GamePacket.AbortGuildDeletionMessage.id to AbortGuildDeletionMessage::class.java,
		GamePacket.RequestMinigameStateMessage.id to RequestMinigameStateMessage::class.java,
		GamePacket.ResponseMinigameStateMessage.id to ResponseMinigameStateMessage::class.java,
		GamePacket.GuildEventLobbyStatesMessage.id to GuildEventLobbyStatesMessage::class.java,
		GamePacket.RaidCitadelHitEnemyMessage.id to RaidCitadelHitEnemyMessage::class.java,
		GamePacket.RaidEnemyHitCitadelMessage.id to RaidEnemyHitCitadelMessage::class.java,
		GamePacket.HolidayEventReceiveCurrencyDrop.id to HolidayEventReceiveCurrencyDrop::class.java,
		GamePacket.DebugClearUpgradeMessage.id to DebugClearUpgradeMessage::class.java,
		GamePacket.DebugClearAllUpgradesMessage.id to DebugClearAllUpgradeMessage::class.java,
		GamePacket.RequestQuestsMessage.id to RequestQuestsMessage::class.java,
		GamePacket.ReceiveQuestsMessage.id to ReceiveQuestsMessage::class.java,
		GamePacket.ClaimQuestRewardMessage.id to ClaimQuestRewardMessage::class.java,
		GamePacket.ClaimedQuestRewardMessage.id to ClaimedQuestRewardMessage::class.java,
		GamePacket.QuestCompletedMessage.id to QuestCompletedMessage::class.java,
		GamePacket.DebugRegeneratDailiesMessage.id to DebugRegeneratDailiesMessage::class.java,
		GamePacket.DebugResetRerollsMessage.id to DebugResetRerollsMessage::class.java,
		GamePacket.RequestQuestRerollMessage.id to RequestQuestRerollMessage::class.java,
		GamePacket.ResponseQuestRerollMessage.id to ResponseQuestRerollMessage::class.java,
		GamePacket.RequestAccountDeletionMessage.id to RequestAccountDeletionMessage::class.java,
		GamePacket.StartQuestMessage.id to StartQuestMessage::class.java,
		GamePacket.RequestItemWithdrawalBoxInfoMessage.id to RequestItemWithdrawalBoxInfoMessage::class.java,
		GamePacket.ReceiveItemWithdrawalBoxInfoMessage.id to ReceiveItemWithdrawalBoxInfoMessage::class.java,
		GamePacket.ClaimItemFromWithdrawalBoxMessage.id to ClaimItemFromWithdrawalBoxMessage::class.java,
		GamePacket.ClaimAllItemsByPlayerFromWithdrawalBoxMessage.id to ClaimAllItemsByPlayerFromWithdrawalBoxMessage::class.java,
		GamePacket.ClaimAllItemsFromWithdrawalBoxMessage.id to ClaimAllItemsFromWithdrawalBoxMessage::class.java,
		GamePacket.DiscardItemFromWithdrawalBoxMessage.id to DiscardItemFromWithdrawalBoxMessage::class.java,
		GamePacket.ClaimedItemFromWithdrawalBoxMessage.id to ClaimedItemFromWithdrawalBoxMessage::class.java,
		GamePacket.ClaimedAllItemsByPlayerFromWithdrawalBoxMessage.id to ClaimedAllItemsByPlayerFromWithdrawalBoxMessage::class.java,
		GamePacket.ClaimedAllItemsFromWithdrawalBoxMessage.id to ClaimedAllItemsFromWithdrawalBoxMessage::class.java,
		GamePacket.RequestBlockedPlayersMessage.id to RequestBlockedPlayersMessage::class.java,
		GamePacket.ReceiveBlockedPlayersMessage.id to ReceiveBlockedPlayersMessage::class.java,
		GamePacket.BlockPlayerMessage.id to BlockPlayerMessage::class.java,
		GamePacket.UnblockPlayerMessage.id to UnblockPlayerMessage::class.java,
		GamePacket.DiscardedItemFromWithdrawalBoxMessage.id to DiscardedItemFromWithdrawalBoxMessage::class.java,
		GamePacket.PauseAdBoostToggleMessage.id to PauseAdBoostToggleMessage::class.java,
		GamePacket.AdBoostEndedMessage.id to AdBoostEndedMessage::class.java,
		GamePacket.DailyExperienceResumeFailedMessage.id to DailyExperienceResumeFailedMessage::class.java,
		GamePacket.CreateSellOfferMessage.id to CreateSellOfferMessage::class.java,
		GamePacket.CancelSellOfferMessage.id to CancelSellOfferMessage::class.java,
		GamePacket.CreateBuyOfferMessage.id to CreateBuyOfferMessage::class.java,
		GamePacket.CancelBuyOfferMessage.id to CancelBuyOfferMessage::class.java,
		GamePacket.SellOfferCreatedConfirmationMessage.id to SellOfferCreatedConfirmationMessage::class.java,
		GamePacket.BuyOfferCreatedConfirmationMessage.id to BuyOfferCreatedConfirmationMessage::class.java,
		GamePacket.RequestPlayerMarketOrdersMessage.id to RequestPlayerMarketOrdersMessage::class.java,
		GamePacket.PlayerMarketOrdersMessage.id to PlayerMarketOrdersMessage::class.java,
		GamePacket.ClaimPlayerMarketOrderItemsMessage.id to ClaimPlayerMarketOrderItemsMessage::class.java,
		GamePacket.PlayerMarketOfferItemsClaimedMessage.id to PlayerMarketOfferItemsClaimedMessage::class.java,
		GamePacket.UpdatePlayerMarketOfferMessage.id to UpdatePlayerMarketOfferMessage::class.java,
		GamePacket.PlayerMarketCollectAllOffersMessage.id to PlayerMarketCollectAllOffersMessage::class.java,
		GamePacket.DebugResetInventoryMessage.id to DebugResetInventoryMessage::class.java,
		GamePacket.DebugFillInventoryWithJunkMessage.id to DebugFillInventoryWithJunkMessage::class.java,
		GamePacket.RequestPetsInfoMessage.id to RequestPetsInfoMessage::class.java,
		GamePacket.ReceivePetsInfoMessage.id to ReceivePetsInfoMessage::class.java,
		GamePacket.StartPetTaskMessage.id to StartPetTaskMessage::class.java,
		GamePacket.CancelPetTaskMessage.id to CancelPetTaskMessage::class.java,
		GamePacket.PetCompletedTaskMessage.id to PetCompletedTaskMessage::class.java,
		GamePacket.UpgradeEquippedPetMessage.id to UpgradeEquippedPetMessage::class.java,
		GamePacket.RequestClanPvmStats.id to RequestClanPvmStats::class.java,
		GamePacket.InviteClanToBossFightMessage.id to InviteClanToBossFightMessage::class.java,
		GamePacket.JoinClanBossFightMessage.id to JoinClanBossFightMessage::class.java,
		GamePacket.LeaveClanBossFightMessage.id to LeaveClanBossFightMessage::class.java,
		GamePacket.StartClanBossFightMessage.id to StartClanBossFightMessage::class.java,
		GamePacket.RequestWithdrawableItemsFromPlayersMessage.id to RequestWithdrawableItemsFromPlayersMessage::class.java,
		GamePacket.ReceiveWithdrawableItemsFromPlayersMessage.id to ReceiveWithdrawableItemsFromPlayersMessage::class.java,
		GamePacket.ClanBossEnemyAttackedPlayersMessage.id to ClanBossEnemyAttackedPlayersMessage::class.java,
		GamePacket.ClanBossPlayersAttackedEnemyMessage.id to ClanBossPlayersAttackedEnemyMessage::class.java,
		GamePacket.ClanBossPlayerDiedMessage.id to ClanBossPlayerDiedMessage::class.java,
		GamePacket.ClanBossPurchaseModifierMessage.id to ClanBossPurchaseModifierMessage::class.java,
		GamePacket.ClanBossPurchaseModifierPurchasedMessage.id to ClanBossPurchaseModifierPurchasedMessage::class.java,
		GamePacket.ClanBossModifierStatesMessage.id to ClanBossModifierStatesMessage::class.java,
		GamePacket.DebugResetClanBossModifiers.id to DebugResetClanBossModifiers::class.java,
		GamePacket.RequestClanBossInfoMessage.id to RequestClanBossInfoMessage::class.java,
		GamePacket.ClanBossDefeatedMessage.id to ClanBossDefeatedMessage::class.java,
		GamePacket.JoinClanBossFightMidRunMessage.id to JoinClanBossFightMidRunMessage::class.java,
		GamePacket.PlayerJoinedClanBossFightMidRunMessage.id to PlayerJoinedClanBossFightMidRunMessage::class.java,
		GamePacket.DebugSetPvmStatMessage.id to DebugSetPvmStatMessage::class.java,
		GamePacket.RecentlyDiedToClanBossMessage.id to RecentlyDiedToClanBossMessage::class.java,
		GamePacket.InventorySwapItemsMessage.id to InventorySwapItemsMessage::class.java,
		GamePacket.GetExterminatingAssignmentMessage.id to GetExterminatingAssignmentMessage::class.java,
		GamePacket.ReceiveExterminatingAssignmentMessage.id to ReceiveExterminatingAssignmentMessage::class.java,
		GamePacket.CompleteExterminatingAssignmentMessage.id to CompleteExterminatingAssignmentMessage::class.java,
		GamePacket.BuyExterminatingUnlockMessage.id to BuyExterminatingUnlockMessage::class.java,
		GamePacket.ReceiveSkillingTicketMessage.id to ReceiveSkillingTicketMessage::class.java,
		GamePacket.GetClaimableClanMemberItemsMessage.id to GetClaimableClanMemberItemsMessage::class.java,
		GamePacket.ClaimClanMemberItemsMessage.id to ClaimClanMemberItemsMessage::class.java,
		GamePacket.SellItemsMessage.id to SellItemsMessage::class.java,
		GamePacket.SendItemsToPlayerMessage.id to SendItemsToPlayerMessage::class.java,
		GamePacket.SendItemsToGuildMessage.id to SendItemsToGuildMessage::class.java,
		GamePacket.GuildUpdateTagMessage.id to GuildUpdateTagMessage::class.java,
		GamePacket.RemovePlaceholderMessage.id to RemovePlaceholderMessage::class.java,
		GamePacket.RaidWaveChangedMessage.id to RaidWaveChangedMessage::class.java,
		GamePacket.SetupRaidBagMessage.id to SetupRaidBagMessage::class.java,
		GamePacket.RaidAggregatedEnemyAttackMessage.id to RaidAggregatedEnemyAttackMessage::class.java,
		GamePacket.RaidVaultItemAddFailedMessage.id to RaidVaultItemAddFailedMessage::class.java,
		GamePacket.ReceiveRaidRollMessage.id to ReceiveRaidRollMessage::class.java,
		GamePacket.ClaimRewardMessage.id to ClaimRewardMessage::class.java,
		GamePacket.ClaimRewardResponseMessage.id to ClaimRewardResponseMessage::class.java,
		GamePacket.ServerUpdateInfoMessage.id to ServerUpdateInfoMessage::class.java,
		GamePacket.RequestApiTokenMessage.id to RequestApiTokenMessage::class.java,
		GamePacket.ApiTokenMessage.id to ApiTokenMessage::class.java,
		GamePacket.RequestCollectionLogMessage.id to RequestCollectionLogMessage::class.java,
		GamePacket.CollectionLogMessage.id to CollectionLogMessage::class.java,
		GamePacket.CollectionLogEntryReceivedMessage.id to CollectionLogEntryReceivedMessage::class.java,
		GamePacket.RequestReimbursementsMessage.id to RequestReimbursementsMessage::class.java,
		GamePacket.ReceiveReimbursementsMessage.id to ReceiveReimbursementsMessage::class.java,
		GamePacket.JoinPlayerPartyMessage.id to JoinPlayerPartyMessage::class.java,
		GamePacket.StartAFKRaidMessage.id to StartAFKRaidMessage::class.java,
		GamePacket.EndAFKRaidMessage.id to EndAFKRaidMessage::class.java,
		GamePacket.GetBestWavesMessage.id to GetBestWavesMessage::class.java,
		GamePacket.OpenItemResultMessage.id to OpenItemResultMessage::class.java,
		GamePacket.GenericMessage.id to GenericMessage::class.java,
		GamePacket.InvitePlayersToContentMessage.id to InvitePlayersToContentMessage::class.java,
		GamePacket.PlayerNotificationMessage.id to PlayerNotificationMessage::class.java,
		GamePacket.RequestPendingClanCreditRewardsMessage.id to RequestPendingClanCreditRewardsMessage::class.java,
		GamePacket.ClaimPendingClanCreditRewardsMessage.id to ClaimPendingClanCreditRewardsMessage::class.java,
		GamePacket.PlayerMarketItemBuyLimitStatus.id to PlayerMarketItemBuyLimitStatus::class.java,
		GamePacket.UpdateConfigsMessage.id to UpdateConfigsMessage::class.java,
		GamePacket.ExterminatingAssignmentProgressedMessage.id to ExterminatingAssignmentProgressedMessage::class.java,
		GamePacket.CofferDepositGoldMessage.id to CofferDepositGoldMessage::class.java,
		GamePacket.CofferWithdrawGoldMessage.id to CofferWithdrawGoldMessage::class.java,
		GamePacket.CofferSacrificeItemsMessage.id to CofferSacrificeItemsMessage::class.java,
		GamePacket.BeginInvocationRitualMessage.id to BeginInvocationRitualMessage::class.java,
		GamePacket.GiveExperienceMessage.id to GiveExperienceMessage::class.java,
		GamePacket.BindOccultCollarMessage.id to BindOccultCollarMessage::class.java,
		GamePacket.SetUpgradeUsageMessage.id to SetUpgradeUsageMessage::class.java,
		GamePacket.MoveVaultItemBetweenTiersMessage.id to MoveVaultItemBetweenTiersMessage::class.java,
		GamePacket.SetGuildVaultAccessTierMessage.id to SetGuildVaultAccessTierMessage::class.java,
		GamePacket.WithdrawMultipleItemsFromGuildMessage.id to WithdrawMultipleItemsFromGuildMessage::class.java,
		GamePacket.GroupIronmanClanStateUpdatedMessage.id to GroupIronmanClanStateUpdatedMessage::class.java,
		GamePacket.GroupIronmanClanPlayerStateMessage.id to GroupIronmanClanPlayerStateMessage::class.java,
		GamePacket.CreateCombatLoadoutMessage.id to CreateCombatLoadoutMessage::class.java,
		GamePacket.GetCombatLoadoutsMessage.id to GetCombatLoadoutsMessage::class.java,
		GamePacket.CombatLoadoutsStateMessage.id to CombatLoadoutsStateMessage::class.java,
		GamePacket.AssignCombatLoadoutToEnemyMessage.id to AssignCombatLoadoutToEnemyMessage::class.java,
		GamePacket.CombatLoadoutCreatedMessage.id to CombatLoadoutCreatedMessage::class.java,
		GamePacket.EquipCombatLoadoutMessage.id to EquipCombatLoadoutMessage::class.java,
		GamePacket.DeleteCombatLoadoutMessage.id to DeleteCombatLoadoutMessage::class.java,
		GamePacket.ExperienceModifierUpdateMessage.id to ExperienceModifierUpdateMessage::class.java,
		GamePacket.WithdrawLeaverDepositItemMessage.id to WithdrawLeaverDepositItemMessage::class.java,
		GamePacket.WithdrawMultipleLeaverDepositItemsMessage.id to WithdrawMultipleLeaverDepositItemsMessage::class.java,
		GamePacket.ActiveSalesUpdatedMessage.id to ActiveSalesUpdatedMessage::class.java,
		GamePacket.SetGuildGoldAccessTierMessage.id to SetGuildGoldAccessTierMessage::class.java,
		GamePacket.SetAutoSellCombatItemsMessage.id to SetAutoSellCombatItemsMessage::class.java,
		GamePacket.PlayerStorageTransferMessage.id to PlayerStorageTransferMessage::class.java,
		GamePacket.PlayerStorageStateMessage.id to PlayerStorageStateMessage::class.java,
		GamePacket.PlayerStorageSetEnabledMessage.id to PlayerStorageSetEnabledMessage::class.java,
		GamePacket.PlayerStorageDepositAllMessage.id to PlayerStorageDepositAllMessage::class.java,
		GamePacket.PlayerStorageWithdrawAllMessage.id to PlayerStorageWithdrawAllMessage::class.java,
		GamePacket.PlayerStorageReorderMessage.id to PlayerStorageReorderMessage::class.java,
		GamePacket.SendFriendRequestMessage.id to SendFriendRequestMessage::class.java,
		GamePacket.AcceptFriendRequestMessage.id to AcceptFriendRequestMessage::class.java,
		GamePacket.DeclineFriendRequestMessage.id to DeclineFriendRequestMessage::class.java,
		GamePacket.CancelFriendRequestMessage.id to CancelFriendRequestMessage::class.java,
		GamePacket.RemoveFriendMessage.id to RemoveFriendMessage::class.java,
		GamePacket.RequestFriendsListMessage.id to RequestFriendsListMessage::class.java,
		GamePacket.ReceiveFriendsListMessage.id to ReceiveFriendsListMessage::class.java,
		GamePacket.ReceiveFriendRequestMessage.id to ReceiveFriendRequestMessage::class.java,
		GamePacket.FriendshipUpdatedMessage.id to FriendshipUpdatedMessage::class.java,
		GamePacket.FriendActionResultMessage.id to FriendActionResultMessage::class.java,
		GamePacket.PlayerRenameRequestMessage.id to PlayerRenameRequestMessage::class.java,
		GamePacket.PlayerRenameResultMessage.id to PlayerRenameResultMessage::class.java,
		GamePacket.ReceivePlayerRenamedMessage.id to ReceivePlayerRenamedMessage::class.java,
		GamePacket.MilestoneNotificationMessage.id to MilestoneNotificationMessage::class.java,
		GamePacket.ReceiveClanRenamedMessage.id to ReceiveClanRenamedMessage::class.java,
		GamePacket.AmmunitionAutoEquippedMessage.id to AmmunitionAutoEquippedMessage::class.java,
		GamePacket.RegisterPushTokenMessage.id to RegisterPushTokenMessage::class.java,
		GamePacket.UnregisterPushTokenMessage.id to UnregisterPushTokenMessage::class.java,
		GamePacket.SetPushCategoriesMessage.id to SetPushCategoriesMessage::class.java,
		GamePacket.RequestCrossServerPlayerActivityMessage.id to RequestCrossServerPlayerActivityMessage::class.java,
		GamePacket.PlayerActivityUpdateMessage.id to PlayerActivityUpdateMessage::class.java,
		GamePacket.AchievementUnlockedMessage.id to AchievementUnlockedMessage::class.java,
		GamePacket.RequestPlayerAchievementsMessage.id to RequestPlayerAchievementsMessage::class.java,
		GamePacket.PlayerAchievementsMessage.id to PlayerAchievementsMessage::class.java,
		GamePacket.ClaimClanQuestRewardMessage.id to ClaimClanQuestRewardMessage::class.java,
		GamePacket.AchievementsUnlockedMessage.id to AchievementsUnlockedMessage::class.java,
		GamePacket.SetPlayerTitleMessage.id to SetPlayerTitleMessage::class.java,
		GamePacket.DebugCommandMessage.id to DebugCommandMessage::class.java,
		GamePacket.DebugCommandResultMessage.id to DebugCommandResultMessage::class.java,
		GamePacket.DebugStateSyncMessage.id to DebugStateSyncMessage::class.java,
		GamePacket.PlayersOnlineStatusMessage.id to PlayersOnlineStatusMessage::class.java,
		GamePacket.ReportClientUiEventMessage.id to ReportClientUiEventMessage::class.java,
		GamePacket.ClanBossPurchaseAllModifiersMessage.id to ClanBossPurchaseAllModifiersMessage::class.java,
		GamePacket.ClanQuestProgressMessage.id to ClanQuestProgressMessage::class.java,
		GamePacket.RemoveClanBuffMessage.id to RemoveClanBuffMessage::class.java,
		GamePacket.RequestClanBuffGainsMessage.id to RequestClanBuffGainsMessage::class.java,
		GamePacket.ClanBuffGainsMessage.id to ClanBuffGainsMessage::class.java,
		GamePacket.RecruitmentRequestMessage.id to RecruitmentRequestMessage::class.java,
		GamePacket.RecruitmentStateMessage.id to RecruitmentStateMessage::class.java,
		GamePacket.ClientPresenceMessage.id to ClientPresenceMessage::class.java,
		GamePacket.RerollClanQuestMessage.id to RerollClanQuestMessage::class.java,
		GamePacket.ReportStoreCurrencyMessage.id to ReportStoreCurrencyMessage::class.java,
		GamePacket.TaskModifiersMessage.id to TaskModifiersMessage::class.java,
		GamePacket.TaskQueueActionMessage.id to TaskQueueActionMessage::class.java,
		GamePacket.TaskQueueStateMessage.id to TaskQueueStateMessage::class.java,
		GamePacket.ClientReadyMessage.id to ClientReadyMessage::class.java,
		GamePacket.ClanQuestMemberDropReceivedMessage.id to ClanQuestMemberDropReceivedMessage::class.java,
		GamePacket.ClearAccountRestrictionsMessage.id to ClearAccountRestrictionsMessage::class.java,
		GamePacket.DecideNewAccountRestrictionsMessage.id to DecideNewAccountRestrictionsMessage::class.java,
		GamePacket.AccountRestrictionsStateMessage.id to AccountRestrictionsStateMessage::class.java,
		GamePacket.SetCombatPositionMessage.id to SetCombatPositionMessage::class.java,
		GamePacket.LobbySettingsStateMessage.id to LobbySettingsStateMessage::class.java,
		GamePacket.PartyJoinRefusedMessage.id to PartyJoinRefusedMessage::class.java,
		GamePacket.ClientFeatureSettingsUpdatedMessage.id to ClientFeatureSettingsUpdatedMessage::class.java,
		GamePacket.RedeemPromoCodeMessage.id to RedeemPromoCodeMessage::class.java,
		GamePacket.PromoCodeResultMessage.id to PromoCodeResultMessage::class.java,
		GamePacket.CreateTowerPartyMessage.id to CreateTowerPartyMessage::class.java,
		GamePacket.StartTowerRunMessage.id to StartTowerRunMessage::class.java,
		GamePacket.TowerRunStartedMessage.id to TowerRunStartedMessage::class.java,
		GamePacket.TowerFloorStartedMessage.id to TowerFloorStartedMessage::class.java,
		GamePacket.TowerFloorClearedMessage.id to TowerFloorClearedMessage::class.java,
		GamePacket.TowerRunEndedMessage.id to TowerRunEndedMessage::class.java,
		GamePacket.TowerBossChestMessage.id to TowerBossChestMessage::class.java,
		GamePacket.TowerRefusedMessage.id to TowerRefusedMessage::class.java,
		GamePacket.QuestBonusProgressMessage.id to QuestBonusProgressMessage::class.java,
		GamePacket.TowerPartyCreatedMessage.id to TowerPartyCreatedMessage::class.java,
		GamePacket.SetAutoEatPercentageMessage.id to SetAutoEatPercentageMessage::class.java,
		GamePacket.AssignCombatLoadoutToTowerFloorsMessage.id to AssignCombatLoadoutToTowerFloorsMessage::class.java,
		GamePacket.TowerEnemyRoundMessage.id to TowerEnemyRoundMessage::class.java,
		GamePacket.TowerClanDropMessage.id to TowerClanDropMessage::class.java,
		GamePacket.TowerLobbySelectionMessage.id to TowerLobbySelectionMessage::class.java,
		GamePacket.RequestHolidayBossStatusMessage.id to RequestHolidayBossStatusMessage::class.java,
		GamePacket.HolidayBossStatusMessage.id to HolidayBossStatusMessage::class.java,
		GamePacket.DonateToHolidayBossMessage.id to DonateToHolidayBossMessage::class.java,
		GamePacket.DonateToHolidayBossResultMessage.id to DonateToHolidayBossResultMessage::class.java,
		GamePacket.HolidayBossDefeatedMessage.id to HolidayBossDefeatedMessage::class.java,
		GamePacket.WardrobeItemsReceivedMessage.id to WardrobeItemsReceivedMessage::class.java,
		GamePacket.SetWardrobeEquippedMessage.id to SetWardrobeEquippedMessage::class.java,
		GamePacket.WardrobeStateMessage.id to WardrobeStateMessage::class.java,
		GamePacket.LeftGroupCombatMessage.id to LeftGroupCombatMessage::class.java,
		GamePacket.HolidayContributorsMessage.id to HolidayContributorsMessage::class.java,
		GamePacket.RequestHolidayContributorsMessage.id to RequestHolidayContributorsMessage::class.java,
		GamePacket.SetTowerFloorFocusRulesMessage.id to SetTowerFloorFocusRulesMessage::class.java,
		GamePacket.SetCombatTargetMessage.id to SetCombatTargetMessage::class.java,
		GamePacket.CombatTargetMessage.id to CombatTargetMessage::class.java,
		GamePacket.SetCombatLoadoutSlotMessage.id to SetCombatLoadoutSlotMessage::class.java,
		GamePacket.DuplicateCombatLoadoutMessage.id to DuplicateCombatLoadoutMessage::class.java,
		GamePacket.SetUseConsumablesMessage.id to SetUseConsumablesMessage::class.java,
		GamePacket.UseConsumablesStateMessage.id to UseConsumablesStateMessage::class.java,
	)
}
