// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.VaultBatchEntry

data class WithdrawMultipleItemsFromGuildMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("Items")
	val items: List<VaultBatchEntry>? = null,
) : NetworkMessage()
