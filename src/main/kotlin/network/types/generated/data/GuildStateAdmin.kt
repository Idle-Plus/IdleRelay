// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanCategory

data class GuildStateAdmin(
	@JsonProperty("IsRecruiting")
	val isRecruiting: Boolean? = null,
	@JsonProperty("Category")
	val category: ClanCategory? = null,
	@JsonProperty("PrimaryLanguage")
	val primaryLanguage: String? = null,
	@JsonProperty("MinimumTotalLevelRequired")
	val minimumTotalLevelRequired: Int? = null,
	@JsonProperty("ActiveGuildApplications")
	val activeGuildApplications: List<GuildApplicationData>? = null,
)
