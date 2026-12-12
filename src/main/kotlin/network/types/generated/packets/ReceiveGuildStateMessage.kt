// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.data.ClanQuestSnapshotDelta
import dev.uraxys.idleclient.network.types.generated.data.GuildStateAdmin
import dev.uraxys.idleclient.network.types.generated.data.GuildStateBuffs
import dev.uraxys.idleclient.network.types.generated.data.GuildStateEconomy
import dev.uraxys.idleclient.network.types.generated.data.GuildStateEvents
import dev.uraxys.idleclient.network.types.generated.data.GuildStateHouse
import dev.uraxys.idleclient.network.types.generated.data.GuildStateMembers
import dev.uraxys.idleclient.network.types.generated.data.GuildStateMeta
import dev.uraxys.idleclient.network.types.generated.data.GuildStateProgress
import dev.uraxys.idleclient.network.types.generated.data.GuildStateQuests
import dev.uraxys.idleclient.network.types.generated.data.GuildStateVault
import dev.uraxys.idleclient.network.types.generated.data.StateChangeMessage

data class ReceiveGuildStateMessage(
	@JsonProperty("IsPartialUpdate")
	val isPartialUpdate: Boolean = false,
	@JsonProperty("Meta")
	val meta: GuildStateMeta? = null,
	@JsonProperty("Progress")
	val progress: GuildStateProgress? = null,
	@JsonProperty("Members")
	val members: GuildStateMembers? = null,
	@JsonProperty("Vault")
	val vault: GuildStateVault? = null,
	@JsonProperty("House")
	val house: GuildStateHouse? = null,
	@JsonProperty("Economy")
	val economy: GuildStateEconomy? = null,
	@JsonProperty("Quests")
	val quests: GuildStateQuests? = null,
	@JsonProperty("QuestChanges")
	val questChanges: ClanQuestSnapshotDelta? = null,
	@JsonProperty("Buffs")
	val buffs: GuildStateBuffs? = null,
	@JsonProperty("Events")
	val events: GuildStateEvents? = null,
	@JsonProperty("Message")
	val message: StateChangeMessage? = null,
	@JsonProperty("Admin")
	val admin: GuildStateAdmin? = null,
) : NetworkMessage()
