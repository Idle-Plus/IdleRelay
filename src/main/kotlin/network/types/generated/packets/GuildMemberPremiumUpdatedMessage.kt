// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class GuildMemberPremiumUpdatedMessage(
	@JsonProperty("PlayerName")
	val playerName: String? = null,
	@JsonProperty("HasPremium")
	val hasPremium: Boolean = false,
	@JsonProperty("HasPremiumPlus")
	val hasPremiumPlus: Boolean = false,
) : NetworkMessage()
