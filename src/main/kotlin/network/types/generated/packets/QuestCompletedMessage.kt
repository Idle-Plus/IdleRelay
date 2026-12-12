// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType
import dev.uraxys.idleclient.network.types.generated.enums.QuestType

data class QuestCompletedMessage(
	@JsonProperty("QuestType")
	val questType: QuestType = QuestType.None,
	@JsonProperty("QuestPeriodType")
	val questPeriodType: QuestPeriodType = QuestPeriodType.None,
	@JsonProperty("PetBoostAtCompletion")
	val petBoostAtCompletion: Float = 0f,
) : NetworkMessage()
