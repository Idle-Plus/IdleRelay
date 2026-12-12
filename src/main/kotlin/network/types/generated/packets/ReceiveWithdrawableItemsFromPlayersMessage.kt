// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdItemAmountNoSender

data class ReceiveWithdrawableItemsFromPlayersMessage(
	@JsonProperty("Items")
	val items: Map<String, List<ItemIdItemAmountNoSender>>? = null,
	@JsonProperty("SenderDisplayNames")
	val senderDisplayNames: Map<String, String>? = null,
) : NetworkMessage()
