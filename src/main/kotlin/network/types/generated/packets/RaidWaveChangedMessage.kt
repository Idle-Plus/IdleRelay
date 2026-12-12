// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class RaidWaveChangedMessage(
	@JsonProperty("WaveNumber")
	val waveNumber: Int = 0,
	@JsonProperty("BossWaveNumber")
	val bossWaveNumber: Int = 0,
	@JsonProperty("WaveEnemies")
	val waveEnemies: List<String>? = null,
) : NetworkMessage()
