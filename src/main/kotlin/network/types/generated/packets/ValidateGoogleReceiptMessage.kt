// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ValidateGoogleReceiptMessage(
	@JsonProperty("Receipt")
	val receipt: String? = null,
	@JsonProperty("Signature")
	val signature: String? = null,
	@JsonProperty("ProductId")
	val productId: String? = null,
) : NetworkMessage()
