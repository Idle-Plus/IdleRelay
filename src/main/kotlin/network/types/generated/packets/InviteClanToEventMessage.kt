// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanEventType

data class InviteClanToEventMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("EventType")
	val eventType: ClanEventType = ClanEventType.None,
) : NetworkMessage()
