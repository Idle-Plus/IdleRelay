// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.enums

import dev.uraxys.idleclient.network.types.NetworkEnum

enum class GuildActionResponse(override val value: Long) : NetworkEnum {
	guild_already_exists(0),
	guild_invalid_characters(1),
	guild_name_too_long(2),
	guild_name_too_short(3),
	guild_creation_requirements_not_met(4),
	invited_player_is_already_in_a_guild(5),
	other_player_is_offline(6),
	guild_is_full(7),
	application_already_active(8),
	application_has_expired(9),
	invitation_has_expired(10),
	guild_not_found(11),
	guild_application_sent(12),
	guild_invitation_sent(13),
	guild_not_recruiting(14),
	guild_gamemode_mismatch(15),
	guild_not_high_enough_rank(16),
	application_accepted(17),
}
