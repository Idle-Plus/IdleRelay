// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class GuildApplicationData(
	@JsonProperty("ApplicantName")
	val applicantName: String? = null,
	@JsonProperty("ApplicantDisplayName")
	val applicantDisplayName: String? = null,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("TotalLevelAtTimeOfApplication")
	val totalLevelAtTimeOfApplication: Int = 0,
)
