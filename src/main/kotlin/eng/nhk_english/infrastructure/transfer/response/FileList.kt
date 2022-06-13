package eng.nhk_english.infrastructure.transfer.response

import com.fasterxml.jackson.annotation.JsonProperty

data class FileList(
    @get:JsonProperty(required=true)@field:JsonProperty(required=true)
    val seq: Long,

    @get:JsonProperty("file_id", required=true)@field:JsonProperty("file_id", required=true)
    val fileID: String,

    @get:JsonProperty("file_title", required=true)@field:JsonProperty("file_title", required=true)
    val fileTitle: String,

    @get:JsonProperty("file_title_sub", required=true)@field:JsonProperty("file_title_sub", required=true)
    val fileTitleSub: String,

    @get:JsonProperty("file_name", required=true)@field:JsonProperty("file_name", required=true)
    val fileName: String,

    @get:JsonProperty("open_time", required=true)@field:JsonProperty("open_time", required=true)
    val openTime: String,

    @get:JsonProperty("close_time", required=true)@field:JsonProperty("close_time", required=true)
    val closeTime: String,

    @get:JsonProperty("onair_date", required=true)@field:JsonProperty("onair_date", required=true)
    val onairDate: String,

    @get:JsonProperty("share_url", required=true)@field:JsonProperty("share_url", required=true)
    val shareURL: String,

    @get:JsonProperty("aa_contents_id", required=true)@field:JsonProperty("aa_contents_id", required=true)
    val aaContentsID: String,

    @get:JsonProperty("aa_measurement_id", required=true)@field:JsonProperty("aa_measurement_id", required=true)
    val aaMeasurementID: String,

    @get:JsonProperty("aa_vinfo1", required=true)@field:JsonProperty("aa_vinfo1", required=true)
    val aaVinfo1: String,

    @get:JsonProperty("aa_vinfo2", required=true)@field:JsonProperty("aa_vinfo2", required=true)
    val aaVinfo2: String,

    @get:JsonProperty("aa_vinfo3", required=true)@field:JsonProperty("aa_vinfo3", required=true)
    val aaVinfo3: String,

    @get:JsonProperty("aa_vinfo4", required=true)@field:JsonProperty("aa_vinfo4", required=true)
    val aaVinfo4: String
)
