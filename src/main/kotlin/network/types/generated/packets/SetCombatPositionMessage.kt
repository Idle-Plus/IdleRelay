// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.CombatPosition

data class SetCombatPositionMessage(
	@JsonProperty("Position")
	val position: CombatPosition = CombatPosition.Unassigned,
	@JsonProperty("MemberIndex")
	val memberIndex: Short = 0,
	@JsonProperty("MemberKey")
	val memberKey: Int = 0,
) : NetworkMessage()
