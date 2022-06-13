package eng.nhk_english.infrastructure.transfer.response

import com.fasterxml.jackson.annotation.JsonProperty

data class DetailList(
    @get:JsonProperty("headline_id", required=true)@field:JsonProperty("headline_id", required=true)
    val headlineID: String,

    val headline: Any? = null,

    @get:JsonProperty("headline_sub")@field:JsonProperty("headline_sub")
    val headlineSub: Any? = null,

    @get:JsonProperty("headline_image")@field:JsonProperty("headline_image")
    val headlineImage: Any? = null,

    @get:JsonProperty("file_list", required=true)@field:JsonProperty("file_list", required=true)
    val fileList: List<FileList>
)
