// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class SetFoodSettingsGroupCombatMessage(
	@JsonProperty("EatPercentage")
	val eatPercentage: Short = 0,
	@JsonProperty("UsingPickyEater")
	val usingPickyEater: Boolean = false,
) : NetworkMessage()
