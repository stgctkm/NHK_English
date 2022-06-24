package eng.nhk_english.domain.model

import com.fasterxml.jackson.databind.PropertyNamingStrategies.*
import com.fasterxml.jackson.databind.annotation.JsonNaming

@JsonNaming(SnakeCaseStrategy::class)
data class Main(
    val siteId: String,
    val programName: String,
    val mode: Long,
    val mediaType: String,
    val mediaCode: String,
    val mediaName: String,
    val siteDetail: String,
    val thumbnailP: String,
    val thumbnailC: Any? = null,
    val schedule: String,
    val officialURL: String,
    val shareURL: String,
    val cornerID: String,
    val cornerName: Any? = null,
    val cornerDetail: Any? = null,
    val programIndex: Boolean,
    val cast: Any? = null,
    val dev: String,
    val detailList: List<DetailList>
)

