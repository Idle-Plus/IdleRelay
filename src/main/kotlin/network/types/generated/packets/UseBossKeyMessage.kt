// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle

data class UseBossKeyMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("SaveKey")
	val saveKey: Boolean = false,
	@JsonProperty("SavedByKeyStorage")
	val savedByKeyStorage: Boolean = false,
	@JsonProperty("KeyConsumedFromStorage")
	val keyConsumedFromStorage: Boolean = false,
	@JsonProperty("AccessAlreadyHeld")
	val accessAlreadyHeld: Boolean = false,
	@JsonProperty("NpcAttackStyleWeakness")
	val npcAttackStyleWeakness: AttackStyle = AttackStyle.None,
	@JsonProperty("FromTaskQueue")
	val fromTaskQueue: Boolean = false,
) : NetworkMessage()
