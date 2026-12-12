// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.ClanBuffType

data class ClanQuestRewardOption(
	@JsonProperty("Type")
	val type: ClanBuffType = ClanBuffType.None,
	@JsonProperty("MagnitudePercent")
	val magnitudePercent: Int = 0,
)
