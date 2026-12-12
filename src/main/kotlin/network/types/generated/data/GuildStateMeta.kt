// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

data class GuildStateMeta(
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GuildDisplayName")
	val guildDisplayName: String? = null,
	@JsonProperty("Tag")
	val tag: String? = null,
	@JsonProperty("RecruitmentMessage")
	val recruitmentMessage: String? = null,
	@JsonProperty("IsPrestige")
	val isPrestige: Boolean = false,
	@JsonProperty("CreationDate")
	val creationDate: Instant? = null,
	@JsonProperty("EarliestPossibleDeletionDate")
	val earliestPossibleDeletionDate: Instant? = null,
	@JsonProperty("InFirstClan")
	val inFirstClan: Boolean? = null,
	@JsonProperty("RecentlyCreated")
	val recentlyCreated: Boolean = false,
)
