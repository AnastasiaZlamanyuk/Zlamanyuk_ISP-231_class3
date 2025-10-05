//6
fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
    return (baseDamage * multiplier).toInt()
}

fun main() {
    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
    println("Нанесён урон: $damage HP")
}