// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanQuestProgressUpdate
import dev.uraxys.idleclient.network.types.generated.data.ExpDelta
import dev.uraxys.idleclient.network.types.generated.data.ItemDelta

data class CompletePlunderTaskMessage(
	@JsonProperty("q")
	val questProgress: ClanQuestProgressUpdate? = null,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("ItemChanges")
	val itemChanges: List<ItemDelta>? = null,
	@JsonProperty("ExpChanges")
	val expChanges: List<ExpDelta>? = null,
	@JsonProperty("nf")
	val itemsNotAdded: List<Int>? = null,
) : NetworkMessage()
