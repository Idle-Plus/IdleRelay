// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.CombatPosition

data class CombatTeamPlayer(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("IsReady")
	val isReady: Boolean = false,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GuildDisplayName")
	val guildDisplayName: String? = null,
	@JsonProperty("HasShowUsTheMoney")
	val hasShowUsTheMoney: Boolean = false,
	@JsonProperty("IsLeader")
	val isLeader: Boolean = false,
	@JsonProperty("Position")
	val position: CombatPosition = CombatPosition.Unassigned,
	@JsonProperty("HasTowerClimber")
	val hasTowerClimber: Boolean = false,
	@JsonProperty("CurrentHealth")
	val currentHealth: Int = 0,
	@JsonProperty("MaxHealth")
	val maxHealth: Int = 0,
	@JsonProperty("EquippedItems")
	val equippedItems: List<Int>? = null,
	@JsonProperty("AttackIntervalMS")
	val attackIntervalMS: Int = 0,
	@JsonProperty("MemberIndex")
	val memberIndex: Short = 0,
	@JsonProperty("HasAuthoritativeMemberIndex")
	val hasAuthoritativeMemberIndex: Boolean = false,
	@JsonProperty("MemberKey")
	val memberKey: Int = 0,
	@JsonProperty("AutoProtections")
	val autoProtections: Boolean = false,
)
