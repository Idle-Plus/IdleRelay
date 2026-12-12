// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.HolidayContributorsKind
import dev.uraxys.idleclient.network.types.generated.enums.HolidayContributorsScope

data class RequestHolidayContributorsMessage(
	@JsonProperty("Kind")
	val kind: HolidayContributorsKind = HolidayContributorsKind.Donations,
	@JsonProperty("Scope")
	val scope: HolidayContributorsScope = HolidayContributorsScope.Event,
) : NetworkMessage()
