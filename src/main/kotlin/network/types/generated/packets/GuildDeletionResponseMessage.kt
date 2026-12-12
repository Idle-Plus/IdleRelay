// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import java.time.Instant

data class GuildDeletionResponseMessage(
	@JsonProperty("EarliestPossibleDeletionDate")
	val earliestPossibleDeletionDate: Instant? = null,
) : NetworkMessage()
