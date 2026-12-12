// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.LeaverDeposit
import java.math.BigDecimal

data class GuildVaultMessage(
	@JsonProperty("Gold")
	val gold: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("Vault")
	val vault: Map<Int, Int>? = null,
	@JsonProperty("TieredItems")
	val tieredItems: Map<Int, Map<Int, Int>>? = null,
	@JsonProperty("LeaverDeposits")
	val leaverDeposits: List<LeaverDeposit>? = null,
) : NetworkMessage()
