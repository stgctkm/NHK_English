package eng.nhk_english.domain.model

import java.time.LocalDateTime

data class Source(
    val name: String,
    val url: String,
    val date: LocalDateTime
) {
    fun dateText() : String {
        return date.toLocalDate().toString()
    }
}