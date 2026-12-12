// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerStorageTransferMessage(
	@JsonProperty("StorageType")
	val storageType: Short = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("IsDeposit")
	val isDeposit: Boolean = false,
	@JsonProperty("NewStorageAmount")
	val newStorageAmount: Long = 0,
) : NetworkMessage()
