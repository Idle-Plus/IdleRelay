// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class SetTaskLoadoutMessage(
	@JsonProperty("TaskType")
	val taskType: TaskType = TaskType.None,
	@JsonProperty("LoadoutIndex")
	val loadoutIndex: Int = 0,
) : NetworkMessage()
