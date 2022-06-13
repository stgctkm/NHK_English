package eng.nhk_english.application

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service


@Service
class FFmpegInvoker {

    @Value("\${ffmpeg.path}")
    val ffmpeg: String = ""

    fun invoke(m3u8: String, fileName: String) {
        val cmd: MutableList<String> = ArrayList()
//        cmd.add("c:/DownloadFiles/freesoft/ffmpeg")
        cmd.add(ffmpeg)
        cmd.add("-i")
        cmd.add(m3u8)
        cmd.add("-c")
        cmd.add("copy")
        cmd.add("-bsf:a")
        cmd.add("aac_adtstoasc")
        cmd.add(fileName)

        val processBuilder = ProcessBuilder(cmd)
        processBuilder.redirectErrorStream(true)

        processBuilder.inheritIO()
        val process = processBuilder.start()
        process.waitFor()
        val ret = process.exitValue()
        println("結果：$ret")
    }
}