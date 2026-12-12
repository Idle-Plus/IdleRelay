// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ReceiveGuildInviteMessage(
	@JsonProperty("PlayerInviting")
	val playerInviting: String? = null,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GuildDisplayName")
	val guildDisplayName: String? = null,
	@JsonProperty("GuildId")
	val guildId: String? = null,
) : NetworkMessage()
