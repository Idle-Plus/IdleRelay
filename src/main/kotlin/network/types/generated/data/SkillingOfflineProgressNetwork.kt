// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.StorageType
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class SkillingOfflineProgressNetwork(
	@JsonProperty("ReceivedItemIds")
	val receivedItemIds: List<Int>? = null,
	@JsonProperty("ReceivedItemAmounts")
	val receivedItemAmounts: List<Int>? = null,
	@JsonProperty("ItemsLost")
	val itemsLost: List<Int>? = null,
	@JsonProperty("ItemsLostAmounts")
	val itemsLostAmounts: List<Int>? = null,
	@JsonProperty("OfflineProgressSkills")
	val offlineProgressSkills: List<Skill>? = null,
	@JsonProperty("OfflineExperiences")
	val offlineExperiences: List<Float>? = null,
	@JsonProperty("TaskTypeToContinue")
	val taskTypeToContinue: TaskType = TaskType.None,
	@JsonProperty("TaskIdToContinue")
	val taskIdToContinue: Short = 0,
	@JsonProperty("ElapsedMs")
	val elapsedMs: Int = 0,
	@JsonProperty("StorageType")
	val storageType: StorageType = StorageType.None,
	@JsonProperty("Segments")
	val segments: List<OfflineTaskSegment>? = null,
	@JsonProperty("ItemsNotAdded")
	val itemsNotAdded: List<Int>? = null,
)
