// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanLeaveReason
import java.time.Instant

data class ClanHistoryEntry(
	@JsonProperty("ClanId")
	val clanId: String? = null,
	@JsonProperty("ClanName")
	val clanName: String? = null,
	@JsonProperty("JoinTime")
	val joinTime: Instant? = null,
	@JsonProperty("LeaveTime")
	val leaveTime: Instant? = null,
	@JsonProperty("LeaveReason")
	val leaveReason: ClanLeaveReason = ClanLeaveReason.Unknown,
	@JsonProperty("ClanDisplayName")
	val clanDisplayName: String? = null,
	@JsonProperty("IsActive")
	val isActive: Boolean = false,
)
