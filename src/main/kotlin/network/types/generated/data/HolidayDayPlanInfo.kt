// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.AttackStyle
import dev.uraxys.idleclient.network.types.generated.enums.HolidayBoostType
import dev.uraxys.idleclient.network.types.generated.enums.HolidayDropArea
import java.time.Instant

data class HolidayDayPlanInfo(
	@JsonProperty("DayIndex")
	val dayIndex: Int = 0,
	@JsonProperty("DayStartUtc")
	val dayStartUtc: Instant? = null,
	@JsonProperty("DayEndUtc")
	val dayEndUtc: Instant? = null,
	@JsonProperty("BossTaskId")
	val bossTaskId: Int = 0,
	@JsonProperty("MaxHp")
	val maxHp: Long = 0,
	@JsonProperty("BoostType")
	val boostType: HolidayBoostType = HolidayBoostType.None,
	@JsonProperty("DropArea")
	val dropArea: HolidayDropArea = HolidayDropArea.None,
	@JsonProperty("BoostMultiplier")
	val boostMultiplier: Float = 0f,
	@JsonProperty("Weakness")
	val weakness: AttackStyle = AttackStyle.None,
	@JsonProperty("MaterialItemIds")
	val materialItemIds: List<Int>? = null,
	@JsonProperty("HuntTasks")
	val huntTasks: List<HolidayHuntTaskInfo>? = null,
)
