// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType
import dev.uraxys.idleclient.network.types.generated.enums.QuestType

data class ClaimedQuestRewardMessage(
	@JsonProperty("QuestType")
	val questType: QuestType = QuestType.None,
	@JsonProperty("QusetPeriodType")
	val qusetPeriodType: QuestPeriodType = QuestPeriodType.None,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("ItemAmount")
	val itemAmount: Int = 0,
	@JsonProperty("ReceivedExperience")
	val receivedExperience: Int = 0,
	@JsonProperty("ReceivedExperienceSkill")
	val receivedExperienceSkill: Short = 0,
	@JsonProperty("ReceivedPetItemId")
	val receivedPetItemId: Int = 0,
) : NetworkMessage()
