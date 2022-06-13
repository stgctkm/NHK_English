package eng.nhk_english.infrastructure.transfer.response

import com.fasterxml.jackson.annotation.JsonProperty

data class Main(
    @get:JsonProperty("site_id", required=true)@field:JsonProperty("site_id", required=true)
    val siteID: String,

    @get:JsonProperty("program_name", required=true)@field:JsonProperty("program_name", required=true)
    val programName: String,

    @get:JsonProperty(required=true)@field:JsonProperty(required=true)
    val mode: Long,

    @get:JsonProperty("media_type", required=true)@field:JsonProperty("media_type", required=true)
    val mediaType: String,

    @get:JsonProperty("media_code", required=true)@field:JsonProperty("media_code", required=true)
    val mediaCode: String,

    @get:JsonProperty("media_name", required=true)@field:JsonProperty("media_name", required=true)
    val mediaName: String,

    @get:JsonProperty("site_detail", required=true)@field:JsonProperty("site_detail", required=true)
    val siteDetail: String,

    @get:JsonProperty("thumbnail_p", required=true)@field:JsonProperty("thumbnail_p", required=true)
    val thumbnailP: String,

    @get:JsonProperty("thumbnail_c")@field:JsonProperty("thumbnail_c")
    val thumbnailC: Any? = null,

    @get:JsonProperty(required=true)@field:JsonProperty(required=true)
    val schedule: String,

    @get:JsonProperty("official_url", required=true)@field:JsonProperty("official_url", required=true)
    val officialURL: String,

    @get:JsonProperty("share_url", required=true)@field:JsonProperty("share_url", required=true)
    val shareURL: String,

    @get:JsonProperty("corner_id", required=true)@field:JsonProperty("corner_id", required=true)
    val cornerID: String,

    @get:JsonProperty("corner_name")@field:JsonProperty("corner_name")
    val cornerName: Any? = null,

    @get:JsonProperty("corner_detail")@field:JsonProperty("corner_detail")
    val cornerDetail: Any? = null,

    @get:JsonProperty("program_index", required=true)@field:JsonProperty("program_index", required=true)
    val programIndex: Boolean,

    val cast: Any? = null,

    @get:JsonProperty(required=true)@field:JsonProperty(required=true)
    val dev: String,

    @get:JsonProperty("detail_list", required=true)@field:JsonProperty("detail_list", required=true)
    val detailList: List<DetailList>
)

