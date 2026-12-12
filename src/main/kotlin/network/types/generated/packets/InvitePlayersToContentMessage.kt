// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.GroupContentType
import dev.uraxys.idleclient.network.types.generated.enums.InvitationTargetType

data class InvitePlayersToContentMessage(
	@JsonProperty("ContentType")
	val contentType: GroupContentType = GroupContentType.None,
	@JsonProperty("Target")
	val target: InvitationTargetType = InvitationTargetType.Clan,
	@JsonProperty("Usernames")
	val usernames: List<String>? = null,
	@JsonProperty("AutoAcceptIfOwnCharacter")
	val autoAcceptIfOwnCharacter: Boolean = false,
) : NetworkMessage()
