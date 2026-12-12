// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.DebugGhostProfile
import dev.uraxys.idleclient.network.types.generated.data.ItemDelta
import java.math.BigDecimal

data class DebugCommandResultMessage(
	@JsonProperty("Success")
	val success: Boolean = false,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("ItemChanges")
	val itemChanges: List<ItemDelta>? = null,
	@JsonProperty("ClearInventoryPlaceholders")
	val clearInventoryPlaceholders: Boolean = false,
	@JsonProperty("GoldChange")
	val goldChange: BigDecimal = BigDecimal.ZERO,
	@JsonProperty("RelogRequired")
	val relogRequired: Boolean = false,
	@JsonProperty("GhostProfiles")
	val ghostProfiles: List<DebugGhostProfile>? = null,
) : NetworkMessage()
