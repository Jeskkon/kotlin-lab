import kotlin.random.Random

abstract class Movable{
    protected var x: Int = 0
    protected var y: Int = 0

    open fun move(x: Int, y: Int) {
        this.x = x
        this.y = y
    }
    fun position() = "$x,$y"
}
interface DiceRoller1{
    fun roll(): Int = Random.nextInt(1,6)
}

open class Player1(name: String): Movable(), DiceRoller1

class PlayerConfused(name: String): Player1(name){
    override fun roll() = Random.nextInt(1,6)
    override fun move(x:Int, y:Int){
        this.x = y
        this.y = x
    }
}

fun main(){
    val player2 = PlayerConfused("John")

    println(player2.position())
    player2.move(player2.roll(), player2.roll())
    println(player2.position())

    println()
}