// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerRenameRequestMessage(
	@JsonProperty("RenameType")
	val renameType: Int = 0,
	@JsonProperty("NewName")
	val newName: String? = null,
) : NetworkMessage()
