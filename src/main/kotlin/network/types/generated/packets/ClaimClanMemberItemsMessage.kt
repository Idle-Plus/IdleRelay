// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class ClaimClanMemberItemsMessage(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("ClaimableMemberItems")
	val claimableMemberItems: Map<Int, Int>? = null,
) : NetworkMessage()
