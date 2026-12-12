// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType

data class RequestQuestRerollMessage(
	@JsonProperty("Period")
	val period: QuestPeriodType = QuestPeriodType.None,
	@JsonProperty("QuestType")
	val questType: Short = 0,
) : NetworkMessage()
