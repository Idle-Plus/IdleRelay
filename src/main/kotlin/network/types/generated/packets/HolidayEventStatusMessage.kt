// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class HolidayEventStatusMessage(
	@JsonProperty("CurrentSupply")
	val currentSupply: Double = 0.0,
	@JsonProperty("PlayerDonatedAmount")
	val playerDonatedAmount: Double = 0.0,
	@JsonProperty("ClanDonatedAmount")
	val clanDonatedAmount: Double = 0.0,
	@JsonProperty("BankedExperiences")
	val bankedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
