// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ValidateiOSReceiptMessage(
	@JsonProperty("SupportsDeliveryReplay")
	val supportsDeliveryReplay: Boolean = false,
	@JsonProperty("RequestId")
	val requestId: String? = null,
	@JsonProperty("Receipt")
	val receipt: String? = null,
	@JsonProperty("ProductId")
	val productId: String? = null,
) : NetworkMessage()
