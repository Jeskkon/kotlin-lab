
interface Logger{
    fun log(msg: String)
}

class ConsoleLogger : Logger{
    override fun log(msg: String) {
        println("[CONSOLE] $msg")
    }
}

class PrefixLogger(val prefix:String): Logger{
    override fun log(msg: String) {
        println("[$prefix] $msg")
    }
}

fun process(logger: Logger){
    logger.log("started")
    logger.log("done")
}

enum class LogLevel(val priority: Int) {
    DEBUG(1),
    INFO(2),
    ERROR(3),
    WARN(4),
}

fun icon(level: LogLevel): String{
    return when(level) {
        LogLevel.DEBUG ->  "[D]"
        LogLevel.INFO ->  "[I]"
        LogLevel.ERROR ->  "[E]"
        LogLevel.WARN ->  "[W]"
    }
}
fun main(){
    process(ConsoleLogger())
    process(PrefixLogger("APP"))

    println(LogLevel.INFO)
    println(LogLevel.INFO.priority)
    println(LogLevel.entries)

    for(level in LogLevel.entries){
        println(icon(level))
    }
}