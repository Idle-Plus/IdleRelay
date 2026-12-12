// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class PlayerRenameResultMessage(
	@JsonProperty("Success")
	val success: Boolean = false,
	@JsonProperty("ResultCode")
	val resultCode: Int = 0,
	@JsonProperty("RenameType")
	val renameType: Int = 0,
	@JsonProperty("NewName")
	val newName: String? = null,
	@JsonProperty("CooldownHoursRemaining")
	val cooldownHoursRemaining: Int = 0,
) : NetworkMessage()
