// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ItemEffectTriggerType

data class ItemSpecialEffectTriggerNetwork(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("EffectsAndPower")
	val effectsAndPower: Map<ItemEffectTriggerType, Int>? = null,
)
