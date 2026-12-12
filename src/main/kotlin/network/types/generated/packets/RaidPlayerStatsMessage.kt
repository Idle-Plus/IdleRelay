// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class RaidPlayerStatsMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("Levels")
	val levels: Map<Skill, Int>? = null,
) : NetworkMessage()
