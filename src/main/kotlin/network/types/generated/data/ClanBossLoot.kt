// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class ClanBossLoot(
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("ToClanCollection")
	val toClanCollection: Boolean = false,
)
