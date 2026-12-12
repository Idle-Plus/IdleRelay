// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.RecruitmentListing
import dev.uraxys.idleclient.network.types.generated.enums.RecruitmentCommand

data class RecruitmentRequestMessage(
	@JsonProperty("RequestId")
	val requestId: String? = null,
	@JsonProperty("Command")
	val command: RecruitmentCommand = RecruitmentCommand.GetState,
	@JsonProperty("Listing")
	val listing: RecruitmentListing? = null,
	@JsonProperty("Target")
	val target: String? = null,
	@JsonProperty("TargetIsDisplayName")
	val targetIsDisplayName: Boolean = false,
	@JsonProperty("Message")
	val message: String? = null,
	@JsonProperty("AcknowledgeWipeOnJoin")
	val acknowledgeWipeOnJoin: Boolean = false,
	@JsonProperty("AcknowledgePrestigeBreak")
	val acknowledgePrestigeBreak: Boolean = false,
) : NetworkMessage()
