// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.GameMode
import java.time.Instant

data class FriendListEntry(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("IsOnline")
	val isOnline: Boolean = false,
	@JsonProperty("ServerId")
	val serverId: String? = null,
	@JsonProperty("LastLogoutUnix")
	val lastLogoutUnix: Long = 0,
	@JsonProperty("FriendsSince")
	val friendsSince: Instant? = null,
	@JsonProperty("GameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("EquippedTitle")
	val equippedTitle: Short = 0,
)
