// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.HolidayActiveBoost
import dev.uraxys.idleclient.network.types.generated.data.HolidayContributorEntry
import dev.uraxys.idleclient.network.types.generated.data.HolidayDayPlanInfo
import java.time.Instant

data class HolidayBossStatusMessage(
	@JsonProperty("Plan")
	val plan: HolidayDayPlanInfo? = null,
	@JsonProperty("CurrentHp")
	val currentHp: Long = 0,
	@JsonProperty("Fighters")
	val fighters: Int = 0,
	@JsonProperty("YourDamage")
	val yourDamage: Long = 0,
	@JsonProperty("Contributors")
	val contributors: Int = 0,
	@JsonProperty("YourFedDamage")
	val yourFedDamage: Long = 0,
	@JsonProperty("FedDamageTotal")
	val fedDamageTotal: Long = 0,
	@JsonProperty("DonationCap")
	val donationCap: Long = 0,
	@JsonProperty("DonationBudgetLeft")
	val donationBudgetLeft: Long = 0,
	@JsonProperty("DamagePerValue")
	val damagePerValue: Double = 0.0,
	@JsonProperty("DonationMinTotalLevel")
	val donationMinTotalLevel: Int = 0,
	@JsonProperty("YourHuntDailyChance")
	val yourHuntDailyChance: Double = 0.0,
	@JsonProperty("Killed")
	val killed: Boolean = false,
	@JsonProperty("KilledAtUtc")
	val killedAtUtc: Instant? = null,
	@JsonProperty("HuntCosmeticIds")
	val huntCosmeticIds: List<Int>? = null,
	@JsonProperty("ActiveBoosts")
	val activeBoosts: List<HolidayActiveBoost>? = null,
	@JsonProperty("TopDamagers")
	val topDamagers: List<HolidayContributorEntry>? = null,
	@JsonProperty("FeedLimit")
	val feedLimit: Long = 0,
	@JsonProperty("YourHuntPresents")
	val yourHuntPresents: Double = 0.0,
	@JsonProperty("YourHuntCombatDamage")
	val yourHuntCombatDamage: Long = 0,
	@JsonProperty("YourHuntFedDamage")
	val yourHuntFedDamage: Long = 0,
) : NetworkMessage()
