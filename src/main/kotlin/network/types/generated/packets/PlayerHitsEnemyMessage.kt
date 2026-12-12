// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanQuestProgressUpdate
import dev.uraxys.idleclient.network.types.generated.data.CombatLootInfo
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class PlayerHitsEnemyMessage(
	@JsonProperty("q")
	val questProgress: ClanQuestProgressUpdate? = null,
	@JsonProperty("Damage")
	val damage: Int = 0,
	@JsonProperty("z")
	val zapDamage: Int = 0,
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("EnemyHealth")
	val enemyHealth: Int = 0,
	@JsonProperty("LootInfo")
	val lootInfo: CombatLootInfo? = null,
	@JsonProperty("Loot")
	val loot: List<Int>? = null,
	@JsonProperty("PlayerId")
	val playerId: Short = 0,
	@JsonProperty("PlayerKey")
	val playerKey: Int = 0,
	@JsonProperty("PlayerReceivingLootId")
	val playerReceivingLootId: Short = 0,
	@JsonProperty("PlayerReceivingLootKey")
	val playerReceivingLootKey: Int = 0,
	@JsonProperty("UseAmmunition")
	val useAmmunition: Boolean = false,
	@JsonProperty("EnemyRespawnTimeMS")
	val enemyRespawnTimeMS: Int = 0,
	@JsonProperty("EndCombat")
	val endCombat: Boolean = false,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
	@JsonProperty("ClearedEncounter")
	val clearedEncounter: Boolean = false,
	@JsonProperty("EncounterLootInfo")
	val encounterLootInfo: CombatLootInfo? = null,
	@JsonProperty("EncounterLootReceiverId")
	val encounterLootReceiverId: Short = 0,
	@JsonProperty("EncounterLootReceiverKey")
	val encounterLootReceiverKey: Int = 0,
	@JsonProperty("UncreditedUsernames")
	val uncreditedUsernames: List<String>? = null,
) : NetworkMessage()
