// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class GuildInvitation(
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GuildId")
	val guildId: String? = null,
	@JsonProperty("Date")
	val date: Instant? = null,
	@JsonProperty("GuildDisplayName")
	val guildDisplayName: String? = null,
)
