// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ApplyCosmeticEffectToItemMessage(
	@JsonProperty("OriginItemId")
	val originItemId: Int = 0,
	@JsonProperty("TargetItemId")
	val targetItemId: Int = 0,
	@JsonProperty("TargetIsEquipped")
	val targetIsEquipped: Boolean = false,
) : NetworkMessage()
