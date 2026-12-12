// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ClaimClanQuestRewardMessage(
	@JsonProperty("Slot")
	val slot: Int = 0,
	@JsonProperty("OptionIndex")
	val optionIndex: Int = 0,
	@JsonProperty("GuildName")
	val guildName: String? = null,
	@JsonProperty("GenerationId")
	val generationId: String? = null,
) : NetworkMessage()
