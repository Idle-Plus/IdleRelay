// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ConfirmationRequiredAction

data class GenericMessage(
	@JsonProperty("LocKey")
	val locKey: String? = null,
	@JsonProperty("Args")
	val args: List<String>? = null,
	@JsonProperty("UseSoftPopup")
	val useSoftPopup: Boolean = false,
	@JsonProperty("ConfirmationAction")
	val confirmationAction: ConfirmationRequiredAction = ConfirmationRequiredAction.None,
	@JsonProperty("BlockBackgroundClose")
	val blockBackgroundClose: Boolean = false,
) : NetworkMessage()
