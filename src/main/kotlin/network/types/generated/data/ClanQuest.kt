// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanQuestCategory
import dev.uraxys.idleclient.network.types.generated.enums.ClanQuestClass
import dev.uraxys.idleclient.network.types.generated.enums.ClanQuestKind
import dev.uraxys.idleclient.network.types.generated.enums.RaidType
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import java.time.Instant

data class ClanQuest(
	@JsonProperty("Slot")
	val slot: Int = 0,
	@JsonProperty("Category")
	val category: ClanQuestCategory = ClanQuestCategory.Skilling,
	@JsonProperty("Kind")
	val kind: ClanQuestKind = ClanQuestKind.None,
	@JsonProperty("Class")
	val clazz: ClanQuestClass = ClanQuestClass.Gathering,
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("Objectives")
	val objectives: List<ClanQuestObjective>? = null,
	@JsonProperty("RewardOptions")
	val rewardOptions: List<ClanQuestRewardOption>? = null,
	@JsonProperty("CreditReward")
	val creditReward: Int = 0,
	@JsonProperty("CompletedAtUtc")
	val completedAtUtc: Instant? = null,
	@JsonProperty("GeneratedAtUtc")
	val generatedAtUtc: Instant? = null,
	@JsonProperty("IsClaimed")
	val isClaimed: Boolean = false,
	@JsonProperty("ClaimedBy")
	val claimedBy: String? = null,
	@JsonProperty("ClaimedOptionIndex")
	val claimedOptionIndex: Int = 0,
	@JsonProperty("Rerolls")
	val rerolls: Int = 0,
	@JsonProperty("CompletionDrops")
	val completionDrops: List<ClanQuestItemDrop>? = null,
	@JsonProperty("MemberDropsPaid")
	val memberDropsPaid: Boolean = false,
	@JsonProperty("IsCompleted")
	val isCompleted: Boolean = false,
	@JsonProperty("AllObjectivesReached")
	val allObjectivesReached: Boolean = false,
	@JsonProperty("Required")
	val required: Int = 0,
	@JsonProperty("Contributed")
	val contributed: Int = 0,
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
)
