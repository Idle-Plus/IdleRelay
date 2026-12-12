// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class AchievementUnlockedMessage(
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
	@JsonProperty("Retroactive")
	val retroactive: Boolean = false,
	@JsonProperty("Secret")
	val secret: Boolean = false,
) : NetworkMessage()
