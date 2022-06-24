package eng.nhk_english.domain.model.command

class MP4(val ffmpeg: String,
          val m3u8: String,
          val fileName: String,
          val directory: String) {

    fun command(): MutableList<String> {
        val cmd: MutableList<String> = ArrayList()
        //        cmd.add("c:/DownloadFiles/freesoft/ffmpeg")
        cmd.add(ffmpeg)
        cmd.add("-i")
        cmd.add(m3u8)
        cmd.add("-c")
        cmd.add("copy")
        cmd.add("-bsf:a")
        cmd.add("aac_adtstoasc")

        val commandWithMetaData = MetaData(fileName, directory).addMetaData(cmd)
        commandWithMetaData.add("%s/%s.mp4".format(directory, fileName))
        return cmd
    }
}