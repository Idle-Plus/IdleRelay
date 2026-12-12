// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import java.time.Instant

data class ChatboxMessage(
	@JsonProperty("ChannelId")
	val channelId: Short = 0,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("GameMode")
	val gameMode: Short = 0,
	@JsonProperty("IsPremium")
	val isPremium: Boolean = false,
	@JsonProperty("IsGilded")
	val isGilded: Boolean = false,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("Sender")
	val sender: String? = null,
	@JsonProperty("IsModerator")
	val isModerator: Boolean = false,
	@JsonProperty("Title")
	val title: Short = 0,
	@JsonProperty("Roles")
	val roles: String? = null,
	@JsonProperty("IsRestricted")
	val isRestricted: Boolean = false,
	@JsonProperty("Timestamp")
	val timestamp: Instant? = null,
) : NetworkMessage()
