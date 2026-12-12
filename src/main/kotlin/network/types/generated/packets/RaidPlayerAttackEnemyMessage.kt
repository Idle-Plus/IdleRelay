// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.RaidType
import dev.uraxys.idleclient.network.types.generated.enums.Skill

data class RaidPlayerAttackEnemyMessage(
	@JsonProperty("RaidType")
	val raidType: RaidType = RaidType.None,
	@JsonProperty("PlayerUsername")
	val playerUsername: String? = null,
	@JsonProperty("EnemyIndex")
	val enemyIndex: Short = 0,
	@JsonProperty("Damage")
	val damage: Int = 0,
	@JsonProperty("z")
	val zapDamage: Int = 0,
	@JsonProperty("LifestealAmount")
	val lifestealAmount: Int = 0,
	@JsonProperty("UsedAmmoItemId")
	val usedAmmoItemId: Int = 0,
	@JsonProperty("ReceivedExperiences")
	val receivedExperiences: Map<Skill, Float>? = null,
) : NetworkMessage()
