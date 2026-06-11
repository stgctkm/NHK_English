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

        val lessonName = fileName
            .replace("ニュースで学ぶ「現代英語」", "")
            .replace("～ハートでつかめ！英語の極意～", "")
            .replace("ハートでつかめ！英語の極意", "")
            .replace("　Ｌｅｓｓｏｎ", "Lesson")
            .replace("　Ｉｎｔｅｒｖｉｅｗ", "Interview")
            .replace("タイムトライアル", "TimeTrial")
            .replace("ＤＡＹ", "Day")
            .replace("エンジョイ・シンプル・イングリッシュ", "")
            .replace("ボキャブライダー", "vocabrider")
            .replace("－", "-")
            .replace("（", "(")
            .replace("）", ")")
            .replace("　", "")
            .replace("?", "")
            .trim()

        commandWithMetaData.add("download/$courseName/${changeNumFullToHalf(lessonName)}.m4a")
        return cmd
    }


    fun changeNumFullToHalf(str: String?): String? {
        var result: String? = null
        if (str != null) {
            val sb = StringBuilder(str)
            for (i in sb.indices) {
                val c = sb[i].code
                if (c in 0xFF10..0xFF19) {
                    sb.setCharAt(i, (c - 0xFEE0).toChar())
                }
            }
            result = sb.toString()
        }
        return result
    }

    public fun changeNumHalfToFull(str: String?): String? {
        var result: String? = null
        if (str != null) {
            val sb = StringBuilder(str)
            for (i in sb.indices)  {
                val c = sb[i].code
                if (c in 0x30..0x39) {
                    sb.setCharAt(i, (c + 0xFEE0).toChar())
                }
            }
            result = sb.toString()
        }
        return result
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

//fun main(args: Array<String>) {
//    println(changeNumFullToHalf("aあ１２３４"))
//}
//
//fun changeNumFullToHalf(str: String?): String? {
//    var result: String? = null
//    if (str != null) {
//        val sb = StringBuilder(str)
//        for (i in sb.indices) {
//            val c = sb[i].code
//            if (c in 0xFF10..0xFF19) {
//                sb.setCharAt(i, (c - 0xFEE0).toChar())
//            }
//        }
//        result = sb.toString()
//    }
//    return result
//}