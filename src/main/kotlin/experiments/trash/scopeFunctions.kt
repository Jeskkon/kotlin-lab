class Config(
    var host: String = "",
    var port: Int = 0,
)

fun main(){
    val raw: String? = "8080"
    val none: String? = null

    raw?.let{ it.toInt()+1 }
    none?.let{ it.toInt()+1 }

    val list = mutableListOf(1,2,3).also{println("size before:${it.size}")}
    list.add(4)
    println(list)

    val address = Config().run{
        host = "db"
        port = 5432
        println("$host: $port")
    }

    val cfg = Config("cache", 6379)
    with(cfg){

    }
}