// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ItemIdWithCost
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType

data class RaidEndRunMessage(
	@JsonProperty("PvmStatType")
	val pvmStatType: PvmStatType = PvmStatType.None,
	@JsonProperty("TimeTakenMs")
	val timeTakenMs: Long = 0,
	@JsonProperty("Wave")
	val wave: Int = 0,
	@JsonProperty("ParticipantCount")
	val participantCount: Short = 0,
	@JsonProperty("Rewards")
	val rewards: Map<String, ItemIdWithCost>? = null,
	@JsonProperty("ExtraRewards")
	val extraRewards: Map<String, ItemIdWithCost>? = null,
	@JsonProperty("CollectionBoxRewards")
	val collectionBoxRewards: Map<String, ItemIdWithCost>? = null,
) : NetworkMessage()
