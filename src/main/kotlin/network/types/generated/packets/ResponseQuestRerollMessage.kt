// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.NetworkQuestEntry
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType

data class ResponseQuestRerollMessage(
	@JsonProperty("Period")
	val period: QuestPeriodType = QuestPeriodType.None,
	@JsonProperty("OldQuestType")
	val oldQuestType: Short = 0,
	@JsonProperty("NewQuest")
	val newQuest: NetworkQuestEntry? = null,
) : NetworkMessage()
