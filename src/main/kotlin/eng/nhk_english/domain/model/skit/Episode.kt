package eng.nhk_english.domain.model.skit

data class Episode(
    val id: Long,

    val programTitle: String,

    val onairDate: String,

    val closedAt: String,

    val streamURL: String,

    val aaContentsID: String,

    val programSubTitle: String
)
{
    fun onAirDate() : String {
        return onairDate.substring(0, onairDate.indexOf('午'))
    }
}
