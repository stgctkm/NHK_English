package eng.nhk_english.domain.model.command

class MetaData(
    val fileName: String,
    val courseName: String
) {

    fun addMetaData(cmd: MutableList<String>): MutableList<String> {
        cmd.add("-metadata")
        cmd.add("title=%s".format(fileName))
        cmd.add("-metadata")
        cmd.add("album=%s".format(courseName))
        cmd.add("-metadata")
        cmd.add("genre=%s".format("English"))
        cmd.add("-metadata")
        cmd.add("artist=%s".format("NHK"))

        return cmd
    }
}