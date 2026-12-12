// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.WaveMilestoneRecord
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType

data class GetBestWavesMessage(
	@JsonProperty("StatType")
	val statType: PvmStatType = PvmStatType.None,
	@JsonProperty("Records")
	val records: List<WaveMilestoneRecord>? = null,
) : NetworkMessage()
