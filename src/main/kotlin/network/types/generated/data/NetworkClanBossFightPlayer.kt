// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class NetworkClanBossFightPlayer(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("Id")
	val id: Short = 0,
	@JsonProperty("CurrentHealth")
	val currentHealth: Short = 0,
	@JsonProperty("MaxHealth")
	val maxHealth: Short = 0,
)
