package main.patterns.creational

object Client{ // no constructor
    fun show(){
        println("$this")
    }
}

fun main(){
    val a = Client
    val b = Client

    a.show()
    b.show()
}