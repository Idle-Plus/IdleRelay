// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.PromoBoost
import dev.uraxys.idleclient.network.types.generated.enums.PromoCodeResult
import java.time.Instant

data class PromoCodeResultMessage(
	@JsonProperty("Result")
	val result: PromoCodeResult = PromoCodeResult.None,
	@JsonProperty("PremiumDaysGranted")
	val premiumDaysGranted: Int = 0,
	@JsonProperty("PremiumEndDate")
	val premiumEndDate: Instant? = null,
	@JsonProperty("GrantedBoosts")
	val grantedBoosts: List<PromoBoost>? = null,
	@JsonProperty("ActiveBoosts")
	val activeBoosts: List<PromoBoost>? = null,
) : NetworkMessage()
