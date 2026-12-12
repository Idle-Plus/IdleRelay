// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.TowerChestMemberResult

data class TowerChestMember(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("Result")
	val result: TowerChestMemberResult = TowerChestMemberResult.Rolled,
)
