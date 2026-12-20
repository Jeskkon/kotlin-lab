package main.patterns.creational
// выбрать один раз окружение, получить его везде и для всего сразу

interface DB{ fun save()}
interface Cloud{ fun connect()}

class Sqlite : DB { override fun save(){} }
class LocalCloud : Cloud { override fun connect(){} }

class PostgreSQL : DB { override fun save(){}}
class S3 : Cloud{ override fun connect(){} }

interface Infra{
    fun DB(): DB
    fun Cloud(): Cloud
}

class Prod : Infra{
    override fun DB(): DB = PostgreSQL()
    override fun Cloud(): Cloud = S3()
}
class Dev : Infra{
    override fun DB(): DB = Sqlite()
    override fun Cloud(): Cloud = LocalCloud()
}

class SomeClass(
    factory: Infra,
){
    val storage = factory.DB()
    val cloud = factory.Cloud()
    fun show(){
        println("$cloud $storage")
    }
}

enum class Stage{
    DEV,
    PROD,
}

fun main() {
    val stage = Stage.valueOf(System.getenv("APP_ENV") ?: "PROD")

    val infra = when(stage){
        Stage.DEV -> Dev()
        Stage.PROD -> Prod()
    }

    val someClass = SomeClass(infra)
    someClass.show()

}
