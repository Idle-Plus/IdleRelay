// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType
import dev.uraxys.idleclient.network.types.generated.enums.QuestType

data class ClaimQuestRewardMessage(
	@JsonProperty("QuestType")
	val questType: QuestType = QuestType.None,
	@JsonProperty("Period")
	val period: QuestPeriodType = QuestPeriodType.None,
) : NetworkMessage()
