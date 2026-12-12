// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class GuildStateProgress(
	@JsonProperty("Experiences")
	val experiences: Map<Skill, Double>? = null,
)
