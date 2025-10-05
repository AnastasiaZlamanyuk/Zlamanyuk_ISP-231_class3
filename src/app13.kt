//13
fun createCounter(): () -> Int {
    var count = 0
    return { ++count }
}

fun main() {
    val kills = createCounter()
    println(kills())
    println(kills())
}