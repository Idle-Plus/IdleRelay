// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.SalePlatform

data class ReportStoreCurrencyMessage(
	@JsonProperty("Platform")
	val platform: SalePlatform = SalePlatform.None,
	@JsonProperty("Currency")
	val currency: String? = null,
) : NetworkMessage()
