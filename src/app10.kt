//10
val greet = fun(name: String) {
    println("Привет, $name!")
}

fun main() {
    greet("Игрок")
    val sum = fun(x: Int, y: Int): Int = x + y
    println(sum(10,15))
    val sum1 = fun(x: Int, y: Int): Int { return x + y}
    println(sum1(10, 15))
}
