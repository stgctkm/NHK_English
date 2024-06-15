package eng.nhk_english.domain.model

import java.time.LocalDate

data class Source(
    val name: String,
    val url: String,
    val date: LocalDate
) {
    fun dateText() : String {
        return date.toString()
    }
}