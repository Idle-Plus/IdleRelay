// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.CombatLoadout
import dev.uraxys.idleclient.network.types.generated.data.EnemyTaskLoadoutEntry
import dev.uraxys.idleclient.network.types.generated.data.TowerFloorFocusEntry
import dev.uraxys.idleclient.network.types.generated.data.TowerFloorLoadoutEntry

data class CombatLoadoutsStateMessage(
	@JsonProperty("Loadouts")
	val loadouts: List<CombatLoadout>? = null,
	@JsonProperty("Assignments")
	val assignments: List<EnemyTaskLoadoutEntry>? = null,
	@JsonProperty("TowerAssignments")
	val towerAssignments: List<TowerFloorLoadoutEntry>? = null,
	@JsonProperty("TowerFocusRules")
	val towerFocusRules: List<TowerFloorFocusEntry>? = null,
) : NetworkMessage()
