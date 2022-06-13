package eng.nhk_english

import eng.nhk_english.application.StreamCapture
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

    final val news = "https://www.nhk.or.jp/radioondemand/json/7512/bangumi_7512_01.json"
    final val english = "https://www.nhk.or.jp/radioondemand/json/0916/bangumi_0916_01.json"
    final val vocabrider = "https://www.nhk.or.jp/radioondemand/json/4121/bangumi_4121_01.json"
    final val enjoySimpleEnglish = "https://www.nhk.or.jp/radioondemand/json/3064/bangumi_3064_01.json"
    final val englishTimeTrial = "https://www.nhk.or.jp/radioondemand/json/2331/bangumi_2331_01.json"
    final val businessEnglish = "https://www.nhk.or.jp/radioondemand/json/6809/bangumi_6809_01.json"

    val programUrls = arrayOf(english);
    override fun run(args: ApplicationArguments?) {
        programUrls.forEach { url ->
            capture.download(url)
        }
    }

}