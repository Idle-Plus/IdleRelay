// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.enums

import dev.uraxys.idleclient.network.types.NetworkEnum

enum class RecruitmentCommand(override val value: Long) : NetworkEnum {
	GetState(0),
	SavePlayerListing(1),
	DeletePlayerListing(2),
	SaveClanListing(3),
	WithdrawApplication(4),
	CancelInvitation(5),
	InvitePlayer(7),
	AcceptInvitation(8),
	DeclineInvitation(9),
	AcceptApplication(10),
	DeclineApplication(11),
	Apply(12),
	BumpPlayerListing(13),
	ClearApplications(14),
}
