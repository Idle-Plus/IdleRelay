// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanBuffGainsWeek

data class ClanBuffGainsMessage(
	@JsonProperty("RequestId")
	val requestId: Int = 0,
	@JsonProperty("Failed")
	val failed: Boolean = false,
	@JsonProperty("Weeks")
	val weeks: List<ClanBuffGainsWeek>? = null,
) : NetworkMessage()
