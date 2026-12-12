// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.FriendListEntry
import dev.uraxys.idleclient.network.types.generated.data.IncomingFriendRequestEntry
import dev.uraxys.idleclient.network.types.generated.data.OutgoingFriendRequestEntry

data class ReceiveFriendsListMessage(
	@JsonProperty("Friends")
	val friends: List<FriendListEntry>? = null,
	@JsonProperty("Incoming")
	val incoming: List<IncomingFriendRequestEntry>? = null,
	@JsonProperty("Outgoing")
	val outgoing: List<OutgoingFriendRequestEntry>? = null,
) : NetworkMessage()
