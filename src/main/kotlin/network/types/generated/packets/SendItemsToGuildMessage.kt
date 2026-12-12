// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SendItemsToGuildMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("Items")
	val items: Map<Int, Int>? = null,
	@JsonProperty("Tier")
	val tier: Int = 0,
) : NetworkMessage()
