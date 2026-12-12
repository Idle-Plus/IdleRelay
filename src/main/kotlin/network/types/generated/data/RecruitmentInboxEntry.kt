// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.RecruitmentCategory
import java.time.Instant

data class RecruitmentInboxEntry(
	@JsonProperty("ClanHandle")
	val clanHandle: String? = null,
	@JsonProperty("ClanName")
	val clanName: String? = null,
	@JsonProperty("PlayerHandle")
	val playerHandle: String? = null,
	@JsonProperty("PlayerName")
	val playerName: String? = null,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("TotalLevel")
	val totalLevel: Int = 0,
	@JsonProperty("CreatedUtc")
	val createdUtc: Instant? = null,
	@JsonProperty("ExpiresUtc")
	val expiresUtc: Instant? = null,
	@JsonProperty("Language")
	val language: String? = null,
	@JsonProperty("Category")
	val category: RecruitmentCategory = RecruitmentCategory.Any,
	@JsonProperty("MemberCount")
	val memberCount: Int = 0,
	@JsonProperty("MaxMembers")
	val maxMembers: Int = 0,
	@JsonProperty("Introduction")
	val introduction: String? = null,
)
