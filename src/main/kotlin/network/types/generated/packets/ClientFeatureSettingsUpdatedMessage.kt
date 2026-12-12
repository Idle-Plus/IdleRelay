// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClientFeatureSettings

data class ClientFeatureSettingsUpdatedMessage(
	@JsonProperty("Settings")
	val settings: ClientFeatureSettings? = null,
) : NetworkMessage()
