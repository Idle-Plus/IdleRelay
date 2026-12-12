// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.QuestPeriodType

data class QuestBonusProgressMessage(
	@JsonProperty("QuestType")
	val questType: Short = 0,
	@JsonProperty("Period")
	val period: QuestPeriodType = QuestPeriodType.None,
	@JsonProperty("Amount")
	val amount: Int = 0,
) : NetworkMessage()
