// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class ActiveExterminatingAssignment(
	@JsonProperty("AssigningExpertId")
	val assigningExpertId: Int = 0,
	@JsonProperty("MonsterName")
	val monsterName: String? = null,
	@JsonProperty("KillsRequired")
	val killsRequired: Int = 0,
	@JsonProperty("KillsAcquired")
	val killsAcquired: Int = 0,
	@JsonProperty("KillsToCompletion")
	val killsToCompletion: Int = 0,
)
