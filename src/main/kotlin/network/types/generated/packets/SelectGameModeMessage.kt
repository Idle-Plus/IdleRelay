// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.AccountRestrictions
import dev.uraxys.idleclient.network.types.generated.enums.GameMode

data class SelectGameModeMessage(
	@JsonProperty("GameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("Restrictions")
	val restrictions: AccountRestrictions? = null,
) : NetworkMessage()
