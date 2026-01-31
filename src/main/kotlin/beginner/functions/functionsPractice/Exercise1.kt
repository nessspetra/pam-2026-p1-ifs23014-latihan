package beginner.functions.functionsPractice
import kotlin.math.PI

class Exercise1 {


    fun circleArea(radius: Int): Double {
        return PI * radius * radius
    }

    fun main() {
        println(circleArea(2)) // 12.566370614359172
    }
}