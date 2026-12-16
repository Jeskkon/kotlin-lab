fun String.toSlug() = lowercase().replace(" ", "-")
fun Int.isValidPort() = this in 1..65535
fun List<Int>.secondOrNull():Int? = if(size >= 2) this[1] else null

class ServerConfig(
    var host: String = "",
    var port: Int = 0,
)

fun main(){
    println("Hello Kotlin World".toSlug())

    println(8080.isValidPort())
    println(70000.isValidPort())

    println(listOf(10,20,30).secondOrNull() ?: -1)
    println(emptyList<Int>().secondOrNull() ?: -1)

    val server = ServerConfig().apply {
        host = "localhost"
        port = 8080
    }
    println("${server.host}:${server.port}")
}