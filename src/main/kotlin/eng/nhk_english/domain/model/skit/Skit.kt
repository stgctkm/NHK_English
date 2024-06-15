package eng.nhk_english.domain.model.skit

import com.fasterxml.jackson.databind.PropertyNamingStrategies.SnakeCaseStrategy
import com.fasterxml.jackson.databind.annotation.JsonNaming

@JsonNaming(SnakeCaseStrategy::class)
data class Skit (
    val id: Long,

    val title: String,

    val radioBroadcast: String,

    val schedule: String,

    val cornerName: String,

    val thumbnailURL: String,

    val seriesDescription: String,

    val seriesURL: String,

    val shareTextTitle: String,

    val shareTextURL: String,

    val shareTextDescription: String,

    val episodes: List<Episode>,

    val sameTagSeries: List<SameTagSeries>
) {
//    fun toJson() = mapper.writeValueAsString(this)
//
//    companion object {
//        fun fromJson(json: String) = mapper.readValue<Welcome>(json)
//    }
}