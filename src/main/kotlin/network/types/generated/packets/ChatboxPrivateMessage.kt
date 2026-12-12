// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.GameMode

data class ChatboxPrivateMessage(
	@JsonProperty("SendingPlayer")
	val sendingPlayer: String? = null,
	@JsonProperty("ReceivingPlayer")
	val receivingPlayer: String? = null,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("SendingPlayerIsPremium")
	val sendingPlayerIsPremium: Boolean = false,
	@JsonProperty("SendingPlayerIsPremiumPlus")
	val sendingPlayerIsPremiumPlus: Boolean = false,
	@JsonProperty("GameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("IsModerator")
	val isModerator: Boolean = false,
	@JsonProperty("SenderTitle")
	val senderTitle: Short = 0,
	@JsonProperty("SenderRoles")
	val senderRoles: String? = null,
	@JsonProperty("SenderIsRestricted")
	val senderIsRestricted: Boolean = false,
	@JsonProperty("EchoToSender")
	val echoToSender: Boolean = false,
) : NetworkMessage()
