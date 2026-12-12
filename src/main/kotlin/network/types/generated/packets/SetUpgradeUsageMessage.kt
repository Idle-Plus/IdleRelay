// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.enums.UpgradeType

data class SetUpgradeUsageMessage(
	@JsonProperty("UpgradeType")
	val upgradeType: UpgradeType = UpgradeType.upgrade_housing,
	@JsonProperty("Enabled")
	val enabled: Boolean = false,
) : NetworkMessage()
