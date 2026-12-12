// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class DonateToHolidayBossResultMessage(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("AmountRemoved")
	val amountRemoved: Int = 0,
	@JsonProperty("AmountReturned")
	val amountReturned: Int = 0,
	@JsonProperty("AmountTaken")
	val amountTaken: Int = 0,
	@JsonProperty("Damage")
	val damage: Long = 0,
	@JsonProperty("ErrorLocKey")
	val errorLocKey: String? = null,
) : NetworkMessage()
