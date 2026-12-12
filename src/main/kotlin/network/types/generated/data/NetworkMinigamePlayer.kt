// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class NetworkMinigamePlayer(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("SkillLevel")
	val skillLevel: Int = 0,
	@JsonProperty("AttackPower")
	val attackPower: Int = 0,
	@JsonProperty("CurrentProgress")
	val currentProgress: Int = 0,
)
