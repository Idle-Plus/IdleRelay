// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class RaidPlayerInfoToRelayToJoiningPlayer(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("IsReady")
	val isReady: Boolean = false,
	@JsonProperty("MaxHealth")
	val maxHealth: Int = 0,
)
