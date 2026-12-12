// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class UpdateGuildVaultAccessMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("HasVaultAccess")
	val hasVaultAccess: Boolean = false,
) : NetworkMessage()
