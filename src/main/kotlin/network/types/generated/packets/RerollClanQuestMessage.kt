// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClanQuestRerollPool

data class RerollClanQuestMessage(
	@JsonProperty("Slot")
	val slot: Int = 0,
	@JsonProperty("Pool")
	val pool: ClanQuestRerollPool = ClanQuestRerollPool.Regular,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GenerationId")
	val generationId: String? = null,
	@JsonProperty("ExpectedRerolls")
	val expectedRerolls: Int = 0,
) : NetworkMessage()
