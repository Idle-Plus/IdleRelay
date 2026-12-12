// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import java.time.Instant

data class PlayerJoinedGuildMessage(
	@JsonProperty("PlayerJoining")
	val playerJoining: String? = null,
	@JsonProperty("IsPremium")
	val isPremium: Boolean = false,
	@JsonProperty("IsPremiumPlus")
	val isPremiumPlus: Boolean = false,
	@JsonProperty("IsOnline")
	val isOnline: Boolean = false,
	@JsonProperty("LogoutTime")
	val logoutTime: Instant? = null,
) : NetworkMessage()
