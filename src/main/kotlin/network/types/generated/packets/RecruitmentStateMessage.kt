// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.RecruitmentState

data class RecruitmentStateMessage(
	@JsonProperty("RequestId")
	val requestId: String? = null,
	@JsonProperty("Success")
	val success: Boolean = false,
	@JsonProperty("Invalidated")
	val invalidated: Boolean = false,
	@JsonProperty("StateRefreshRequired")
	val stateRefreshRequired: Boolean = false,
	@JsonProperty("OutcomeUnknown")
	val outcomeUnknown: Boolean = false,
	@JsonProperty("Error")
	val error: String? = null,
	@JsonProperty("State")
	val state: RecruitmentState? = null,
	@JsonProperty("Feedback")
	val feedback: GenericMessage? = null,
) : NetworkMessage()
