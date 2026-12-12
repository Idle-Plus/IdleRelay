// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class ServerLoginTimings(
	@JsonProperty("AuthMs")
	val authMs: Int = 0,
	@JsonProperty("SessionMs")
	val sessionMs: Int = 0,
	@JsonProperty("DatabaseLoadMs")
	val databaseLoadMs: Int = 0,
	@JsonProperty("PlayerSetupMs")
	val playerSetupMs: Int = 0,
	@JsonProperty("TotalMs")
	val totalMs: Int = 0,
)
