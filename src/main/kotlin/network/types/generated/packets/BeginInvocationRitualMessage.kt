// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class BeginInvocationRitualMessage(
	@JsonProperty("RelicItemId")
	val relicItemId: Int = 0,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("UsedRitualPower")
	val usedRitualPower: Int = 0,
	@JsonProperty("SessionStarted")
	val sessionStarted: Boolean = false,
) : NetworkMessage()
