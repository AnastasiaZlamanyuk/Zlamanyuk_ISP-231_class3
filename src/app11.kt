//11
val attack = { enemy: String -> println("Атакован $enemy!") }
val calculateDamage = { base: Int, multiplier: Double -> (base * multiplier).toInt() }
fun main() {
    val hello: () -> Unit = { println("Hello Kotlin") }
    hello()
    hello()
    attack("Гоблин")
    println("Урон: ${calculateDamage(10, 1.5)}")
}

