// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanQuestProgressUpdate
import dev.uraxys.idleclient.network.types.generated.data.ExpDelta
import dev.uraxys.idleclient.network.types.generated.data.ItemDelta
import dev.uraxys.idleclient.network.types.generated.data.TaskModifier

data class CompleteTaskMessage(
	@JsonProperty("q")
	val questProgress: ClanQuestProgressUpdate? = null,
	@JsonProperty("TaskType")
	val taskType: Short = 0,
	@JsonProperty("TaskId")
	val taskId: Short = 0,
	@JsonProperty("ItemChanges")
	val itemChanges: List<ItemDelta>? = null,
	@JsonProperty("ExpChanges")
	val expChanges: List<ExpDelta>? = null,
	@JsonProperty("StorageType")
	val storageType: Short = 0,
	@JsonProperty("p")
	val procs: List<TaskModifier>? = null,
	@JsonProperty("sc")
	val storageCosts: List<ItemDelta>? = null,
	@JsonProperty("nf")
	val itemsNotAdded: List<Int>? = null,
) : NetworkMessage()
