// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.TowerGaze

data class EnemyHitsPlayerMessage(
	@JsonProperty("DamageInflicted")
	val damageInflicted: Int = 0,
	@JsonProperty("FoodConsumedItemId")
	val foodConsumedItemId: Int = 0,
	@JsonProperty("FoodConsumedFromStorage")
	val foodConsumedFromStorage: Boolean = false,
	@JsonProperty("PlayerId")
	val playerId: Short = 0,
	@JsonProperty("PlayerKey")
	val playerKey: Int = 0,
	@JsonProperty("PlayerCurrentHealth")
	val playerCurrentHealth: Short = 0,
	@JsonProperty("NextAttackStyle")
	val nextAttackStyle: Short = 0,
	@JsonProperty("Dodge")
	val dodge: Boolean = false,
	@JsonProperty("AttackStyle")
	val attackStyle: Short = 0,
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("LethalHitNegated")
	val lethalHitNegated: Boolean = false,
	@JsonProperty("Volley")
	val volley: Boolean = false,
	@JsonProperty("Shielded")
	val shielded: Boolean = false,
	@JsonProperty("Gaze")
	val gaze: TowerGaze? = null,
) : NetworkMessage()
