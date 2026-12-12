// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.PlayerActivity

data class PlayerActivityUpdateMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("Activity")
	val activity: PlayerActivity? = null,
	@JsonProperty("Equipment")
	val equipment: List<Int>? = null,
	@JsonProperty("WardrobeEquipped")
	val wardrobeEquipped: List<Int>? = null,
) : NetworkMessage()
