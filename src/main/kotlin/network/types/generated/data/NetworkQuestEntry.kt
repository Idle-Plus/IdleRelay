// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class NetworkQuestEntry(
	@JsonProperty("QuestType")
	val questType: Short = 0,
	@JsonProperty("QuestState")
	val questState: Short = 0,
	@JsonProperty("Completions")
	val completions: Int = 0,
	@JsonProperty("RequiredCompletions")
	val requiredCompletions: Int = 0,
	@JsonProperty("PetBoostAtCompletion")
	val petBoostAtCompletion: Float = 0f,
)
