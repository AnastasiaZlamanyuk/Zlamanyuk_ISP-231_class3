//8
fun isPlayerAlive(health: Int): Boolean = health > 0
fun main() {
    println(isPlayerAlive(health = 10))
    println(isPlayerAlive(health = 0))
}