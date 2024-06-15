package eng.nhk_english.domain.model.skit

data class SameTagSeries(
    val id: Long,

    val title: String,

    val radioBroadcast: String,

    val cornerName: String,

    val onairDate: String,

    val thumbnailURL: String,

    val linkURL: String,

    val seriesSiteID: String,

    val cornerSiteID: String
) {
}