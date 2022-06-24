package eng.nhk_english.application

import eng.nhk_english.domain.model.Course
import eng.nhk_english.domain.model.Sources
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

    fun download(course: Course) {
        val sources: Sources = audioSourcesOf(course.url)
        sources.list.forEach{
            ffmpegInvoker.invoke(it.url, "%s.%s".format(it.name, it.dateText()), course.courseName)
        }
    }

}