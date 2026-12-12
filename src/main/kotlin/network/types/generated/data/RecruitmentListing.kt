// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.RecruitmentCategory
import dev.uraxys.idleclient.network.types.generated.enums.RecruitmentRegion
import java.time.Instant

data class RecruitmentListing(
	@JsonProperty("Language")
	val language: String? = null,
	@JsonProperty("Category")
	val category: RecruitmentCategory = RecruitmentCategory.Any,
	@JsonProperty("Region")
	val region: RecruitmentRegion = RecruitmentRegion.Any,
	@JsonProperty("Introduction")
	val introduction: String? = null,
	@JsonProperty("Visible")
	val visible: Boolean = false,
	@JsonProperty("MinimumTotalLevel")
	val minimumTotalLevel: Int = 0,
	@JsonProperty("BumpedUtc")
	val bumpedUtc: Instant? = null,
	@JsonProperty("ExpiresUtc")
	val expiresUtc: Instant? = null,
)
