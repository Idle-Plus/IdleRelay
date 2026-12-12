// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.AfkRaidInfo
import dev.uraxys.idleclient.network.types.generated.data.WaveMilestoneRecord

data class StartAFKRaidMessage(
	@JsonProperty("AfkRaidInfo")
	val afkRaidInfo: AfkRaidInfo? = null,
	@JsonProperty("WaveMilestoneRecord")
	val waveMilestoneRecord: WaveMilestoneRecord? = null,
) : NetworkMessage()
