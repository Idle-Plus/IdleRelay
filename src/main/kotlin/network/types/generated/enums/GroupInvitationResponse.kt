// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.enums

import dev.uraxys.idleclient.network.types.NetworkEnum

enum class GroupInvitationResponse(override val value: Long) : NetworkEnum {
	success(0),
	player_not_found(1),
	player_is_busy(2),
	application_expired(3),
	exterminating_monster_not_assigned(4),
	generic_failure(5),
	group_ironman_failure(6),
}
