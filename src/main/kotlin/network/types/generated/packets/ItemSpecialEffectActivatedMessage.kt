// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemSpecialEffectTriggerNetwork

data class ItemSpecialEffectActivatedMessage(
	@JsonProperty("AppliedEffects")
	val appliedEffects: List<ItemSpecialEffectTriggerNetwork>? = null,
) : NetworkMessage()
