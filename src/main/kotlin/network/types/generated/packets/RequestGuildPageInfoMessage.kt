// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.PlayerActivity
import dev.uraxys.idleclient.network.types.generated.enums.PvmStatType

data class RequestGuildPageInfoMessage(
	@JsonProperty("QuestSnapshotOnly")
	val questSnapshotOnly: Boolean = false,
	@JsonProperty("PvmStats")
	val pvmStats: Map<PvmStatType, Int>? = null,
	@JsonProperty("ClanMemberActivities")
	val clanMemberActivities: Map<String, PlayerActivity>? = null,
) : NetworkMessage()
