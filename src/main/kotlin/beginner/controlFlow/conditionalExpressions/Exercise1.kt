package beginner.controlFlow.conditionalExpressions
import kotlin.random.Random

class Exercise1 {


    fun main() {
        val firstResult = Random.nextInt(6)
        val secondResult = Random.nextInt(6)
        if (firstResult == secondResult)
            println("You win :)")
        else
            println("You lose :(")
    }
}