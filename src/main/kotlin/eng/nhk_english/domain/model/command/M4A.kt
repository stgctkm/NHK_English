package eng.nhk_english.domain.model.command

class M4A(val ffmpeg: String,
          val m3u8: String,
          val fileName: String,
          val courseName: String) {

    fun command(): MutableList<String> {
        val cmd: MutableList<String> = ArrayList()
        cmd.add(ffmpeg)
        cmd.add("-y")
        cmd.add("-http_seekable")
        cmd.add("0")
        cmd.add("-i")
        cmd.add(m3u8)
        val commandWithMetaData = MetaData(fileName, courseName).addMetaData(cmd)
        // 出力先
//        commandWithMetaData.add("download/%s/%s.m4a".format(courseName, fileName))
        commandWithMetaData.add("download/$courseName/$fileName.m4a")
        return cmd
    }

//    fun command(): MutableList<String> {
//        val cmd: MutableList<String> = ArrayList()
//        cmd.add(ffmpeg)
//        cmd.add("-i")
//        cmd.add(m3u8)
//        cmd.add("-c")
//        cmd.add("copy")
//        val commandWithMetaData = MetaData(fileName, directory).addMetaData(cmd)
//        commandWithMetaData.add("%s/%s.m4a".format(directory, fileName))
//        return cmd
//    }

//    command_ffmpeg = %Q[
//    ffmpeg -y -http_seekable 0
//    -i "#{master_m3u8}" #{@output_options}
//    -metadata album="#{file_dirname}#{program_title}"
//    -metadata title="#{lesson_title}"
//    -metadata artist="NHK"
//    -metadata album_artist="#{program_sub + lesson_title_sub}"
//    -metadata date="#{record_year}"
//    -timeout 60 "#{file_path}" 2>&1]

}