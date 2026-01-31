package intermediate.extensionFunctions

class Exercise1 {
    fun Int.isPositive(): Boolean = this > 0

    fun main() {
        println(1.isPositive())
        // true
    }
}