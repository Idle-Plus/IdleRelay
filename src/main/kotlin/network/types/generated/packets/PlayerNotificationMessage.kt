// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.PlayerNotificationType

data class PlayerNotificationMessage(
	@JsonProperty("LocKey")
	val locKey: String? = null,
	@JsonProperty("Args")
	val args: List<String>? = null,
	@JsonProperty("UseSoftPopup")
	val useSoftPopup: Boolean = false,
	@JsonProperty("NotificationType")
	val notificationType: PlayerNotificationType = PlayerNotificationType.None,
	@JsonProperty("SenderUsername")
	val senderUsername: String? = null,
	@JsonProperty("SenderDisplayName")
	val senderDisplayName: String? = null,
	@JsonProperty("ReceivedItems")
	val receivedItems: Map<Int, Int>? = null,
) : NetworkMessage()
