// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.TaskModifierEffect
import dev.uraxys.idleclient.network.types.generated.enums.TaskModifierSource

data class TaskModifier(
	@JsonProperty("s")
	val source: TaskModifierSource = TaskModifierSource.None,
	@JsonProperty("r")
	val ref: Int = 0,
	@JsonProperty("e")
	val effect: TaskModifierEffect = TaskModifierEffect.None,
	@JsonProperty("v")
	val value: Float = 0f,
)
