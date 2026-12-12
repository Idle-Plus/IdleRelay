// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SendGuildApplicationMessage(
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("AcknowledgeWipeOnJoin")
	val acknowledgeWipeOnJoin: Boolean = false,
) : NetworkMessage()
