// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.PurchaseLimitScope

data class PurchaseLimitScopeCountDto(
	@JsonProperty("Scope")
	val scope: PurchaseLimitScope = PurchaseLimitScope.None,
	@JsonProperty("Used")
	val used: Short = 0,
)
