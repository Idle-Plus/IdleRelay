// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.packets

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.NetworkMessage

data class MilestoneNotificationMessage(
	@JsonProperty("AchieverUsername")
	val achieverUsername: String? = null,
	@JsonProperty("Type")
	val type: Int = 0,
	@JsonProperty("Source")
	val source: Int = 0,
	@JsonProperty("Skill")
	val skill: String? = null,
	@JsonProperty("Level")
	val level: Int = 0,
	@JsonProperty("ItemId")
	val itemId: Int = 0,
	@JsonProperty("Name")
	val name: String? = null,
	@JsonProperty("Count")
	val count: Int = 0,
	@JsonProperty("GameMode")
	val gameMode: String? = null,
	@JsonProperty("IsIronman")
	val isIronman: Boolean = false,
	@JsonProperty("Clan")
	val clan: String? = null,
	@JsonProperty("Timestamp")
	val timestamp: Long = 0,
) : NetworkMessage()
