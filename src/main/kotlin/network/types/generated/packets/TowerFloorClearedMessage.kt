// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TowerMemberReward
import dev.uraxys.idleclient.network.types.generated.data.TowerReward

data class TowerFloorClearedMessage(
	@JsonProperty("Floor")
	val floor: Int = 0,
	@JsonProperty("ClearMs")
	val clearMs: Int = 0,
	@JsonProperty("BossSkipped")
	val bossSkipped: Boolean = false,
	@JsonProperty("NewClanHighest")
	val newClanHighest: Boolean = false,
	@JsonProperty("ClanHighestFloor")
	val clanHighestFloor: Int = 0,
	@JsonProperty("Rewards")
	val rewards: List<TowerReward>? = null,
	@JsonProperty("MemberRewards")
	val memberRewards: List<TowerMemberReward>? = null,
) : NetworkMessage()
