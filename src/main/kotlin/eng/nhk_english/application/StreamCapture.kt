package eng.nhk_english.application

import eng.nhk_english.domain.Sources
import org.springframework.stereotype.Service

@Service
class StreamCapture(
    val audioUrlRepository: AudioUrlRepository,
    val ffmpegInvoker: FFmpegInvoker
) {

    fun audioSourcesOf(programUrl: String): Sources {
        val sources: Sources = audioUrlRepository.audioSourcesOf(programUrl)
        return sources;
    }

    fun download(programUrl: String) {
        val sources: Sources = audioSourcesOf(programUrl)
        sources.list.forEach{
            ffmpegInvoker.invoke(it.url, "%s.%s.mp4".format(it.name, it.dateText()))
        }
    }

}