package eng.nhk_english.application

import eng.nhk_english.domain.model.command.M4A
import eng.nhk_english.domain.model.command.MP3
import eng.nhk_english.domain.model.command.MP4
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

//        val cmd: MutableList<String> = M4A(ffmpeg, m3u8, fileName, directory).command()
//        val cmd: MutableList<String> = MP4(ffmpeg, m3u8, fileName, directory).command()
        val cmd: MutableList<String> = MP3(ffmpeg, m3u8, fileName, directory).command()


        val processBuilder = ProcessBuilder(cmd)
        processBuilder.redirectErrorStream(true)

        processBuilder.inheritIO()
        val process = processBuilder.start()
        process.waitFor()
        val ret = process.exitValue()
        println("結果：$ret")
    }

//    private fun mp4Command(
//        m3u8: String,
//        fileName: String,
//        directory: String
//    ): MutableList<String> {
//        val cmd: MutableList<String> = ArrayList()
//        //        cmd.add("c:/DownloadFiles/freesoft/ffmpeg")
//        cmd.add(ffmpeg)
//        cmd.add("-i")
//        cmd.add(m3u8)
//        cmd.add("-c")
//        cmd.add("copy")
//        cmd.add("-metadata")
//        cmd.add("title=%s".format(fileName))
//        cmd.add("-metadata")
//        cmd.add("album=%s".format(directory))
//        cmd.add("-metadata")
//        cmd.add("genre=%s".format("English"))
//        cmd.add("-metadata")
//        cmd.add("artist=%s".format("NHK"))
//        cmd.add("-bsf:a")
//        cmd.add("aac_adtstoasc")
//        cmd.add("%s/%s.mp4".format(directory, fileName))
//        return cmd
//    }
//
//    private fun m4aCommand(
//        m3u8: String,
//        fileName: String,
//        directory: String
//    ): MutableList<String> {
//        val cmd: MutableList<String> = ArrayList()
//        cmd.add(ffmpeg)
//        cmd.add("-i")
//        cmd.add(m3u8)
//        cmd.add("-c")
//        cmd.add("copy")
//        cmd.add("-metadata")
//        cmd.add("title=%s".format(fileName))
//        cmd.add("-metadata")
//        cmd.add("album=%s".format(directory))
//        cmd.add("-metadata")
//        cmd.add("genre=%s".format("English"))
//        cmd.add("-metadata")
//        cmd.add("artist=%s".format("NHK"))
//        cmd.add("%s/%s.m4a".format(directory, fileName))
//        return cmd
//    }
//
//    private fun mp3Command(
//        m3u8: String,
//        fileName: String,
//        directory: String
//    ): MutableList<String> {
//        val cmd: MutableList<String> = ArrayList()
//        //        cmd.add("c:/DownloadFiles/freesoft/ffmpeg")
//        cmd.add(ffmpeg)
//        cmd.add("-i")
//        cmd.add(m3u8)
//        cmd.add("-write_xing")
//        cmd.add("0")
//
//
//        cmd.add("-metadata")
//        cmd.add("title=%s".format(fileName))
//        cmd.add("-metadata")
//        cmd.add("album=%s".format(directory))
//        cmd.add("-metadata")
//        cmd.add("genre=%s".format("English"))
//        cmd.add("-metadata")
//        cmd.add("artist=%s".format("NHK"))
////        cmd.add("-bsf:a")
////        cmd.add("aac_adtstoasc")
//        cmd.add("%s/%s.mp3".format(directory, fileName))
//        return cmd
//    }
}