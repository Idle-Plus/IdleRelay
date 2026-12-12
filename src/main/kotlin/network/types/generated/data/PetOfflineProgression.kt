// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class PetOfflineProgression(
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("TaskId")
	val taskId: Int = 0,
	@JsonProperty("ExperienceReceived")
	val experienceReceived: Float = 0f,
	@JsonProperty("ItemsReceived")
	val itemsReceived: Map<Int, Int>? = null,
	@JsonProperty("ItemsLost")
	val itemsLost: Map<Int, Int>? = null,
	@JsonProperty("OldLevel")
	val oldLevel: Short = 0,
	@JsonProperty("NewLevel")
	val newLevel: Short = 0,
)
