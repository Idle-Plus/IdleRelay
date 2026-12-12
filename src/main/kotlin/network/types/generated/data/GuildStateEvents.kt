// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class GuildStateEvents(
	@JsonProperty("Serialized")
	val serialized: String? = null,
	@JsonProperty("SkillingTickets")
	val skillingTickets: Map<Skill, Int>? = null,
	@JsonProperty("SkillingPartyCompletions")
	val skillingPartyCompletions: Int? = null,
)
