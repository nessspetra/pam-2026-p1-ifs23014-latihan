package intermediate.extensionFunctions

class Exercise2 {
    fun String.toLowercaseString(): String = this.lowercase()

    fun main() {
        println("Hello World!".toLowercaseString())
        // hello world!
    }
}