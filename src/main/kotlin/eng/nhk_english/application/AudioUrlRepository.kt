package eng.nhk_english.application

import eng.nhk_english.domain.model.Sources

interface AudioUrlRepository {
    fun audioSourcesOf(programUrl: String): Sources
}