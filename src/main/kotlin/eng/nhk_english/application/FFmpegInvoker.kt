package eng.nhk_english.application

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.nio.file.Files
import java.nio.file.Paths


@Service
class FFmpegInvoker {

    @Value("\${ffmpeg.path}")
    val ffmpeg: String = ""

    fun invoke(m3u8: String, fileName: String, directory: String) {

        val dir = Paths.get(directory)
        Files.createDirectories(dir)

        val cmd: MutableList<String> = ArrayList()
//        cmd.add("c:/DownloadFiles/freesoft/ffmpeg")
        cmd.add(ffmpeg)
        cmd.add("-i")
        cmd.add(m3u8)
        cmd.add("-c")
        cmd.add("copy")
        cmd.add("-metadata")
        cmd.add("title=%s".format(fileName))
        cmd.add("-metadata")
        cmd.add("album=%s".format(directory))
        cmd.add("-metadata")
        cmd.add("genre=%s".format("English"))
        cmd.add("-metadata")
        cmd.add("artist=%s".format("NHK"))
        cmd.add("-bsf:a")
        cmd.add("aac_adtstoasc")
        cmd.add("%s/%s".format(directory, fileName))


        val processBuilder = ProcessBuilder(cmd)
        processBuilder.redirectErrorStream(true)

        processBuilder.inheritIO()
        val process = processBuilder.start()
        process.waitFor()
        val ret = process.exitValue()
        println("結果：$ret")
    }
}