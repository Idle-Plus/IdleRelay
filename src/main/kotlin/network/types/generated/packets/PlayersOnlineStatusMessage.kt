// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayersOnlineStatusMessage(
	@JsonProperty("Usernames")
	val usernames: List<String>? = null,
	@JsonProperty("Statuses")
	val statuses: Map<String, Boolean>? = null,
	@JsonProperty("PresenceUpdate")
	val presenceUpdate: Boolean = false,
	@JsonProperty("DisplayNames")
	val displayNames: Map<String, String>? = null,
) : NetworkMessage()
