// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class WardrobeStateMessage(
	@JsonProperty("Owned")
	val owned: List<Int>? = null,
	@JsonProperty("Equipped")
	val equipped: List<Int>? = null,
) : NetworkMessage()
