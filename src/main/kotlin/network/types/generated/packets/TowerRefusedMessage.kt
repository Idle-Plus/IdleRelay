// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.TowerRefusalReason

data class TowerRefusedMessage(
	@JsonProperty("Reason")
	val reason: TowerRefusalReason = TowerRefusalReason.None,
	@JsonProperty("MemberName")
	val memberName: String? = null,
) : NetworkMessage()
