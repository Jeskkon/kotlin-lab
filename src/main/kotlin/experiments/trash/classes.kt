package main.experiments.trash

class Server(val name: String, val port: Int = 8080, ){
    fun address() = "$name:$port"
}

data class Endpoint(val service: String, val port: Int)

fun main(){
    val auth = Server("auth")
    val billing = Server("billing", 8082)

    println(auth.address())
    println(billing.address())

    val e1 = Endpoint("auth", 8081)
    println(e1)
    val e2 = e1.copy(port = 9090)
    println(e2)
    println(e1)

    println()

    println("${Server("db") == Server("db")}")
    println("${Endpoint("db", 5432) == Endpoint("db",5432)}")

    val (service, port) = e1
    println("$service on $port")

}