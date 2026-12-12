// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GroupMemberStatsUpdatedMessage(
	@JsonProperty("MemberId")
	val memberId: Short = 0,
	@JsonProperty("MemberKey")
	val memberKey: Int = 0,
	@JsonProperty("MemberHealth")
	val memberHealth: Short = 0,
	@JsonProperty("MemberMaxHealth")
	val memberMaxHealth: Short = 0,
	@JsonProperty("MemberAttackInterval")
	val memberAttackInterval: Int = 0,
) : NetworkMessage()
