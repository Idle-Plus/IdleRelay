// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SetChatboxChannelConfigurationMessage(
	@JsonProperty("ChannelId")
	val channelId: Short = 0,
	@JsonProperty("Enabled")
	val enabled: Boolean = false,
	@JsonProperty("NotificationsEnabled")
	val notificationsEnabled: Boolean = false,
) : NetworkMessage()
