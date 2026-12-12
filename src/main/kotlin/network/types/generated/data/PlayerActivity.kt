// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.PlayerActivityType
import java.time.Instant

data class PlayerActivity(
	@JsonProperty("Type")
	val type: PlayerActivityType = PlayerActivityType.Unknown,
	@JsonProperty("TaskType")
	val taskType: Int = 0,
	@JsonProperty("ActivityIdentifierId")
	val activityIdentifierId: Int = 0,
	@JsonProperty("StartTime")
	val startTime: Instant? = null,
)
