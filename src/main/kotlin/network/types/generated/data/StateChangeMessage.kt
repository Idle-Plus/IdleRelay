// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class StateChangeMessage(
	@JsonProperty("LocalizationKey")
	val localizationKey: String? = null,
	@JsonProperty("Args")
	val args: List<String>? = null,
)
