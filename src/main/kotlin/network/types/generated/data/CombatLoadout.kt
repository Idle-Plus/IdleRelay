// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class CombatLoadout(
	@JsonProperty("Id")
	val id: Int = 0,
	@JsonProperty("Name")
	val name: String? = null,
	@JsonProperty("Items")
	val items: List<Int>? = null,
)
