// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.CombatTeamPlayer
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle

data class InformNewMemberOfExistinGroupMembersMessage(
	@JsonProperty("ExistingMembers")
	val existingMembers: List<CombatTeamPlayer>? = null,
	@JsonProperty("LocalMemberIndex")
	val localMemberIndex: Short? = null,
	@JsonProperty("LocalMemberKey")
	val localMemberKey: Int = 0,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("NpcAttackStyleWeakness")
	val npcAttackStyleWeakness: AttackStyle = AttackStyle.None,
) : NetworkMessage()
