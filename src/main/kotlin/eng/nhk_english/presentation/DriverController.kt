package eng.nhk_english.presentation

import eng.nhk_english.application.StreamCapture
import eng.nhk_english.domain.AudioUrls
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class DriverController(
    val capture: StreamCapture
) {
    final val news = "https://www.nhk.or.jp/radioondemand/json/7512/bangumi_7512_01.json"
    final val english = "https://www.nhk.or.jp/radioondemand/json/0916/bangumi_0916_01.json"
    final val vocabrider = "https://www.nhk.or.jp/radioondemand/json/4121/bangumi_4121_01.json"
    final val enjoySimpleEnglish = "https://www.nhk.or.jp/radioondemand/json/3064/bangumi_3064_01.json"
    final val englishTimeTrial = "https://www.nhk.or.jp/radioondemand/json/2331/bangumi_2331_01.json"
    final val businessEnglish = "https://www.nhk.or.jp/radioondemand/json/6809/bangumi_6809_01.json"

//    val programUrls = arrayOf(news, english);
    val programUrls = arrayOf(businessEnglish);

    @GetMapping("/")
    fun test() {
//        programUrls.forEach { url ->
//            capture.download(url)
//        }
    }
}