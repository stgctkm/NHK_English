package eng.nhk_english.domain.model.command

class MP3(val ffmpeg: String,
          val m3u8: String,
          val fileName: String,
          val directory: String) {

//    fun command(): MutableList<String> {
//        val cmd: MutableList<String> = ArrayList()
//        cmd.add(ffmpeg)
//        cmd.add("-i")
//        cmd.add(m3u8)
//        cmd.add("-write_xing")
//        cmd.add("0")
//        val commandWithMetaData = MetaData(fileName, directory).addMetaData(cmd)
//        commandWithMetaData.add("%s/%s.mp3".format(directory, fileName))
//        return cmd
//    }

    fun command(): MutableList<String> {
        val cmd: MutableList<String> = ArrayList()
        cmd.add(ffmpeg)
        cmd.add("-i")
        cmd.add(m3u8)
        cmd.add("-movflags")
        cmd.add("faststart")
        cmd.add("-c")
        cmd.add("copy")
        cmd.add("-bsf:a")
        cmd.add("aac_adtstoasc")
        val commandWithMetaData = MetaData(fileName, directory).addMetaData(cmd)
        commandWithMetaData.add("%s/%s.mp3".format(directory, fileName))
        return cmd
    }

}