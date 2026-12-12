// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GroupCombatMemberDiedMessage(
	@JsonProperty("MemberId")
	val memberId: Short = 0,
	@JsonProperty("MemberKey")
	val memberKey: Int = 0,
) : NetworkMessage()
