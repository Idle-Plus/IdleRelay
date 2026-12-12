// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkPetInfo

data class ReceivePetsInfoMessage(
	@JsonProperty("PetInfos")
	val petInfos: List<NetworkPetInfo>? = null,
) : NetworkMessage()
