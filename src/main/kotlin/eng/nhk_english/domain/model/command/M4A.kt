package eng.nhk_english.domain.model.command

class M4A(val ffmpeg: String,
          val m3u8: String,
          val fileName: String,
          val directory: String) {

    fun command(): MutableList<String> {
        val cmd: MutableList<String> = ArrayList()
        cmd.add(ffmpeg)
        cmd.add("-i")
        cmd.add(m3u8)
        cmd.add("-c")
        cmd.add("copy")
        val commandWithMetaData = MetaData(fileName, directory).addMetaData(cmd)
        commandWithMetaData.add("%s/%s.m4a".format(directory, fileName))
        return cmd
    }

}