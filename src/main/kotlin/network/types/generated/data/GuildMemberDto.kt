// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.GameMode
import dev.uraxys.idleclient.network.types.generated.enums.GuildRank
import java.time.Instant

data class GuildMemberDto(
	@JsonProperty("Username")
	val username: String? = null,
	@JsonProperty("DisplayName")
	val displayName: String? = null,
	@JsonProperty("Rank")
	val rank: GuildRank = GuildRank.member,
	@JsonProperty("ActiveServerId")
	val activeServerId: String? = null,
	@JsonProperty("HasVaultAccess")
	val hasVaultAccess: Boolean = false,
	@JsonProperty("VaultAccessTier")
	val vaultAccessTier: Int = 0,
	@JsonProperty("GameMode")
	val gameMode: GameMode = GameMode.NotSelected,
	@JsonProperty("IsPremium")
	val isPremium: Boolean = false,
	@JsonProperty("IsGilded")
	val isGilded: Boolean = false,
	@JsonProperty("EquippedTitle")
	val equippedTitle: Short = 0,
	@JsonProperty("LogoutTime")
	val logoutTime: Instant? = null,
	@JsonProperty("JoinDate")
	val joinDate: Instant? = null,
)
