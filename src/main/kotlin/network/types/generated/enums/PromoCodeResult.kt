// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.enums

import dev.uraxys.idleclient.network.types.NetworkEnum

enum class PromoCodeResult(override val value: Long) : NetworkEnum {
	None(0),
	Success(1),
	Invalid(2),
	Expired(3),
	AlreadyRedeemed(4),
	TooNew(5),
	TooOld(6),
	GameModeNotEligible(7),
	Restricted(8),
	LimitReached(9),
	RateLimited(10),
	Error(11),
	PremiumAlreadyOwned(12),
}
