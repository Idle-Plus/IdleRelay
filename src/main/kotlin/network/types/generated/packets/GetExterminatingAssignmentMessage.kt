// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GetExterminatingAssignmentMessage(
	@JsonProperty("ExterminatingExpertId")
	val exterminatingExpertId: Short = 0,
	@JsonProperty("CancelExistingOne")
	val cancelExistingOne: Boolean = false,
) : NetworkMessage()
