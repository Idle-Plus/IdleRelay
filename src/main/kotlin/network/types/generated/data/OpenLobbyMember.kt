// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class OpenLobbyMember(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("TotalLevel")
	val totalLevel: Int = 0,
	@JsonProperty("Score")
	val score: Int = 0,
)
