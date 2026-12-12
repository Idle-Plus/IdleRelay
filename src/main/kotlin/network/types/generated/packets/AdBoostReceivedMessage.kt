// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class AdBoostReceivedMessage(
	@JsonProperty("StartTimeTicks")
	val startTimeTicks: Long = 0,
	@JsonProperty("BoostedSeconds")
	val boostedSeconds: Int = 0,
	@JsonProperty("BoostsClaimed")
	val boostsClaimed: Short = 0,
) : NetworkMessage()
