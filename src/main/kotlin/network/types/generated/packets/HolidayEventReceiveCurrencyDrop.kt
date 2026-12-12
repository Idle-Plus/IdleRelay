// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.HolidayEventCurrencyDropSource

data class HolidayEventReceiveCurrencyDrop(
	@JsonProperty("Amount")
	val amount: Int = 0,
	@JsonProperty("Source")
	val source: HolidayEventCurrencyDropSource = HolidayEventCurrencyDropSource.None,
) : NetworkMessage()
