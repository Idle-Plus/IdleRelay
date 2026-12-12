// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.AttackType

data class SetAttackTypeDefenseMessage(
	@JsonProperty("AttackType")
	val attackType: AttackType = AttackType.None,
) : NetworkMessage()
