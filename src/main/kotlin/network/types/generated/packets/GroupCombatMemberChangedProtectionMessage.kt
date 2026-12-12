// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GroupCombatMemberChangedProtectionMessage(
	@JsonProperty("AttackType")
	val attackType: Short = 0,
	@JsonProperty("MemberIndex")
	val memberIndex: Short = 0,
	@JsonProperty("MemberKey")
	val memberKey: Int = 0,
) : NetworkMessage()
