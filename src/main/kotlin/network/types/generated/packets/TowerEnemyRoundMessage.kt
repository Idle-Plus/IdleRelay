// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TowerEnemyHit
import dev.uraxys.idleclient.network.types.generated.data.TowerGaze

data class TowerEnemyRoundMessage(
	@JsonProperty("Hits")
	val hits: List<TowerEnemyHit>? = null,
	@JsonProperty("Gazes")
	val gazes: List<TowerGaze>? = null,
) : NetworkMessage()
