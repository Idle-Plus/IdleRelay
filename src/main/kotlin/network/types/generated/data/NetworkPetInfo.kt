// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class NetworkPetInfo(
	@JsonProperty("Skill")
	val skill: Skill = Skill.None,
	@JsonProperty("Experience")
	val experience: Float = 0f,
	@JsonProperty("HasOccultCollar")
	val hasOccultCollar: Boolean = false,
)
