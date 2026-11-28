data class Endpoint(val service: String, val port: Int)

val endpoints = listOf(
    Endpoint("auth", 8081),
    Endpoint("billing", 8082),
    Endpoint("gateway", 8080),
    Endpoint("cache", 6379)
)
fun findPort(service:String):Int =
    endpoints.find { it.service == service }?.port ?: -1


fun main(){

    println(endpoints.filter{it.port>8080})

    val result = endpoints.map { endpoint -> "${endpoint.service}:${endpoint.port}" }
    println(result)

    println(findPort("billing"))
    println(findPort("db"))

}
