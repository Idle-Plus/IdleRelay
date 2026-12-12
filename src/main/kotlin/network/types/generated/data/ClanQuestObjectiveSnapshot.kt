// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class ClanQuestObjectiveSnapshot(
	@JsonProperty("s")
	val slot: Int = 0,
	@JsonProperty("o")
	val objectiveIndex: Int = 0,
	@JsonProperty("p")
	val contributed: Int = 0,
	@JsonProperty("c")
	val contributions: Map<String, Int>? = null,
)
