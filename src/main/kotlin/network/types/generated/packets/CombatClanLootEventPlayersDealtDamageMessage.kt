// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdWithCost
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class CombatClanLootEventPlayersDealtDamageMessage(
	@JsonProperty("PlayerDamagesByIndex")
	val playerDamagesByIndex: Map<Short, Int>? = null,
	@JsonProperty("PlayerExperiencesByIndex")
	val playerExperiencesByIndex: Map<Short, Map<Skill, Float>>? = null,
	@JsonProperty("ReceivedLoot")
	val receivedLoot: Map<String, ItemIdWithCost>? = null,
	@JsonProperty("BonusLoot")
	val bonusLoot: Map<String, List<ItemIdWithCost>>? = null,
) : NetworkMessage()
