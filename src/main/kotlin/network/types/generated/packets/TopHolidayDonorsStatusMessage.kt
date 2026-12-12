// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class TopHolidayDonorsStatusMessage(
	@JsonProperty("TopPlayerDonors")
	val topPlayerDonors: Map<String, Double>? = null,
	@JsonProperty("TopClanDonors")
	val topClanDonors: Map<String, Double>? = null,
) : NetworkMessage()
