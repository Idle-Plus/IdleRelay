// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiptValidatedMessage(
	@JsonProperty("ProductId")
	val productId: String? = null,
	@JsonProperty("RequestId")
	val requestId: String? = null,
	@JsonProperty("AlreadyDelivered")
	val alreadyDelivered: Boolean = false,
	@JsonProperty("Retryable")
	val retryable: Boolean = false,
	@JsonProperty("TransactionId")
	val transactionId: String? = null,
) : NetworkMessage()
