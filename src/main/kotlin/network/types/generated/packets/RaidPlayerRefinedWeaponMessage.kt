// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class RaidPlayerRefinedWeaponMessage(
	@JsonProperty("PlayerUsername")
	val playerUsername: String? = null,
	@JsonProperty("RefinedItemId")
	val refinedItemId: Int = 0,
	@JsonProperty("GemstoneItemId")
	val gemstoneItemId: Int = 0,
) : NetworkMessage()
