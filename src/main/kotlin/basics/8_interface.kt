import kotlin.random.Random

interface DiceRoller{
    fun roll(): Int = Random.nextInt(1, 6)
}

class Machine: DiceRoller{
    override fun roll(): Int = Random.nextInt(1, 6)
}

fun main(){
    val machine = Machine()
    println(machine.roll())
}
