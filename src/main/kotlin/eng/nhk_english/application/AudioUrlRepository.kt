package eng.nhk_english.application

import eng.nhk_english.domain.Sources

interface AudioUrlRepository {
    fun audioSourcesOf(programUrl: String): Sources
}