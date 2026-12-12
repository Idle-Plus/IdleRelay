// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdItemAmount

data class ReceiveItemWithdrawalBoxInfoMessage(
	@JsonProperty("Items")
	val items: Map<String, List<ItemIdItemAmount>>? = null,
) : NetworkMessage()
