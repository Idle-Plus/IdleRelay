// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.HolidayContributorEntry
import dev.uraxys.idleclient.network.types.generated.data.HolidayHuntFindEntry
import dev.uraxys.idleclient.network.types.generated.enums.HolidayContributorsKind
import dev.uraxys.idleclient.network.types.generated.enums.HolidayContributorsScope

data class HolidayContributorsMessage(
	@JsonProperty("Kind")
	val kind: HolidayContributorsKind = HolidayContributorsKind.Donations,
	@JsonProperty("Scope")
	val scope: HolidayContributorsScope = HolidayContributorsScope.Event,
	@JsonProperty("Players")
	val players: List<HolidayContributorEntry>? = null,
	@JsonProperty("Clans")
	val clans: List<HolidayContributorEntry>? = null,
	@JsonProperty("Finds")
	val finds: List<HolidayHuntFindEntry>? = null,
) : NetworkMessage()
