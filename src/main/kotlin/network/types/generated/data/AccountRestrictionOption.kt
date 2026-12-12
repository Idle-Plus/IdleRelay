// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.AccountRestrictionCategory

data class AccountRestrictionOption(
	@JsonProperty("Category")
	val category: AccountRestrictionCategory = AccountRestrictionCategory.None,
	@JsonProperty("Id")
	val id: Int = 0,
)
