package eng.nhk_english

import eng.nhk_english.application.StreamCapture
import eng.nhk_english.domain.model.Course
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.stereotype.Component


@SpringBootApplication
class NhkEnglishApplication

fun main(args: Array<String>) {
    runApplication<NhkEnglishApplication>(*args)
}


@Component
class Runner(val capture: StreamCapture) : ApplicationRunner {

    override fun run(args: ApplicationArguments?) {
//        capture.download(Course.news)
//        capture.download(Course.english)
//        capture.download(Course.englishTimeTrial)
//        capture.download(Course.enjoySimpleEnglish)
//        capture.download(Course.vocabrider)
//        capture.download(Course.businessEnglish)
        Course.values().forEach { course ->  capture.download(course) }
    }


}