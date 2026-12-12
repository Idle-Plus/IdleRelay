// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty

data class RecruitmentState(
	@JsonProperty("PlayerListing")
	val playerListing: RecruitmentListing? = null,
	@JsonProperty("ClanListing")
	val clanListing: RecruitmentListing? = null,
	@JsonProperty("IsInClan")
	val isInClan: Boolean = false,
	@JsonProperty("CanManageClan")
	val canManageClan: Boolean = false,
	@JsonProperty("ClanHandle")
	val clanHandle: String? = null,
	@JsonProperty("InvitationsReceived")
	val invitationsReceived: List<RecruitmentInboxEntry>? = null,
	@JsonProperty("ApplicationsSent")
	val applicationsSent: List<RecruitmentInboxEntry>? = null,
	@JsonProperty("ApplicationsReceived")
	val applicationsReceived: List<RecruitmentInboxEntry>? = null,
	@JsonProperty("InvitationsSent")
	val invitationsSent: List<RecruitmentInboxEntry>? = null,
)
