// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.ClientPlatform

data class SessionTicketMessage(
	@JsonProperty("SessionTicket")
	val sessionTicket: String? = null,
	@JsonProperty("UniqueDeviceId")
	val uniqueDeviceId: String? = null,
	@JsonProperty("ClientVersion")
	val clientVersion: String? = null,
	@JsonProperty("ConfigVersion")
	val configVersion: Float = 0f,
	@JsonProperty("ForceLogIn")
	val forceLogIn: Boolean = false,
	@JsonProperty("SupportsTaskQueue")
	val supportsTaskQueue: Boolean = false,
	@JsonProperty("ReportsClientReady")
	val reportsClientReady: Boolean = false,
	@JsonProperty("SupportsMultiEnemyCombat")
	val supportsMultiEnemyCombat: Boolean = false,
	@JsonProperty("SupportsArcaneTower")
	val supportsArcaneTower: Boolean = false,
	@JsonProperty("InstallId")
	val installId: String? = null,
	@JsonProperty("Platform")
	val platform: ClientPlatform = ClientPlatform.Unknown,
) : NetworkMessage()
