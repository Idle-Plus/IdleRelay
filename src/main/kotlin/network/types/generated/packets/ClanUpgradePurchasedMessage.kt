// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.UpgradeType

data class ClanUpgradePurchasedMessage(
	@JsonProperty("Upgrade")
	val upgrade: UpgradeType = UpgradeType.upgrade_housing,
	@JsonProperty("Username")
	val username: String? = null,
) : NetworkMessage()
