package eng.nhk_english.domain.model

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class FileList(
    val seq: Long,
    val fileId: String,
    val fileTitle: String,
    val fileTitleSub: String,
    val fileName: String,
    val openTime: String,
    val closeTime: String,
    val onairDate: String,
    val shareURL: String,
    val aaContentsID: String,
    val aaMeasurementID: String,
    val aaVinfo1: String,
    val aaVinfo2: String,
    val aaVinfo3: String,
    val aaVinfo4: String
)
