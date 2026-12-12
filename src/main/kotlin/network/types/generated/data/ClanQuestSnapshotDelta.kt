// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class ClanQuestSnapshotDelta(
	@JsonProperty("e")
	val viewId: String? = null,
	@JsonProperty("b")
	val baseVersion: Long = 0,
	@JsonProperty("v")
	val viewVersion: Long = 0,
	@JsonProperty("r")
	val revision: Long = 0,
	@JsonProperty("o")
	val objectives: List<ClanQuestObjectiveSnapshot>? = null,
)
