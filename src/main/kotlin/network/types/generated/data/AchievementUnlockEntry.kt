// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class AchievementUnlockEntry(
	@JsonProperty("AchievementId")
	val achievementId: Int = 0,
	@JsonProperty("NameKey")
	val nameKey: String? = null,
	@JsonProperty("Difficulty")
	val difficulty: Short = 0,
	@JsonProperty("SteamApiName")
	val steamApiName: String? = null,
	@JsonProperty("GooglePlayId")
	val googlePlayId: String? = null,
	@JsonProperty("GameCenterId")
	val gameCenterId: String? = null,
	@JsonProperty("Secret")
	val secret: Boolean = false,
)
