// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerStorageWithdrawAllMessage(
	@JsonProperty("StorageType")
	val storageType: Short = 0,
	@JsonProperty("ItemIds")
	val itemIds: List<Int>? = null,
	@JsonProperty("Amounts")
	val amounts: List<Long>? = null,
) : NetworkMessage()
