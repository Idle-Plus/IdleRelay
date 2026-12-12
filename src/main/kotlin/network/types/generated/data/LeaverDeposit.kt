// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanLeaveReason
import java.math.BigDecimal
import java.time.Instant

data class LeaverDeposit(
	@JsonProperty("Id")
	val id: String? = null,
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DepositTime")
	val depositTime: Instant? = null,
	@JsonProperty("Reason")
	val reason: ClanLeaveReason = ClanLeaveReason.Unknown,
	@JsonProperty("Items")
	val items: Map<Int, Int>? = null,
	@JsonProperty("Gold")
	val gold: BigDecimal = BigDecimal.ZERO,
)
