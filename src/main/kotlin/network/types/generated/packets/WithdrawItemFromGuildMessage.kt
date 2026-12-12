// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class WithdrawItemFromGuildMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("Tier")
	val tier: Int = 0,
) : NetworkMessage()
