// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventBossType
import dev.uraxys.idleclient.network.types.generated.enums.RaidType
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class ReceiveMemberProfileMessage(
	@JsonProperty("SkillExperiences")
	val skillExperiences: Map<Skill, Double>? = null,
	@JsonProperty("Equipment")
	val equipment: List<Int>? = null,
	@JsonProperty("WardrobeEquipped")
	val wardrobeEquipped: List<Int>? = null,
	@JsonProperty("TaskType")
	val taskType: TaskType = TaskType.None,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("CreditsAccumulated")
	val creditsAccumulated: Int = 0,
	@JsonProperty("JoinDateTicks")
	val joinDateTicks: Long = 0,
	@JsonProperty("InRaidLobby")
	val inRaidLobby: Boolean = false,
	@JsonProperty("ActiveRaidType")
	val activeRaidType: RaidType = RaidType.None,
	@JsonProperty("InClanEvent")
	val inClanEvent: Boolean = false,
	@JsonProperty("ActiveBossType")
	val activeBossType: ClanEventBossType = ClanEventBossType.None,
	@JsonProperty("IsOnline")
	val isOnline: Boolean = false,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GuildDisplayName")
	val guildDisplayName: String? = null,
	@JsonProperty("PlayerDisplayName")
	val playerDisplayName: String? = null,
	@JsonProperty("InJoinableParty")
	val inJoinableParty: Boolean = false,
	@JsonProperty("TowerFloor")
	val towerFloor: Int = 0,
) : NetworkMessage()
