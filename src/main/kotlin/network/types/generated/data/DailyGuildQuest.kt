// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class DailyGuildQuest(
	@JsonProperty("EntityId")
	val entityId: Int = 0,
	@JsonProperty("FullAmountRequired")
	val fullAmountRequired: Int = 0,
	@JsonProperty("AmountContributed")
	val amountContributed: Int = 0,
	@JsonProperty("Type")
	val type: TaskType = TaskType.None,
	@JsonProperty("IsCompleted")
	val isCompleted: Boolean = false,
)
