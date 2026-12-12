// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import java.math.BigDecimal

data class CofferWithdrawGoldMessage(
	@JsonProperty("Amount")
	val amount: BigDecimal = BigDecimal.ZERO,
) : NetworkMessage()
