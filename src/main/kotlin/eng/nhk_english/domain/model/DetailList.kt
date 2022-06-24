package eng.nhk_english.domain.model

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class DetailList(
    val headlineID: String,
    val headline: Any? = null,
    val headlineSub: Any? = null,
    val headlineImage: Any? = null,
    val fileList: List<FileList>
)
