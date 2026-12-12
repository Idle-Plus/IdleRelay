// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class ReceiveCombatGroupMemberProfileMessage(
	@JsonProperty("MemberUsername")
	val memberUsername: String? = null,
	@JsonProperty("EquippedItems")
	val equippedItems: List<Int>? = null,
	@JsonProperty("CombatSkillLevels")
	val combatSkillLevels: Map<Skill, Int>? = null,
) : NetworkMessage()
