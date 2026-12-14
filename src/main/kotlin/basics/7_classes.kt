class Player(name: String){
    val name: String = name
    get() = field.uppercase()

    var score: Int = 0
        set(value) {
            require(value > 0)
            field = value
        }
}

fun main(){
    val person = Player("Dmitry")
    person.score = -10
    println(person.score) // 0 by default
}