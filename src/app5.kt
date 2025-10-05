//5
fun upgradeWeapon(weapon: MutableList<String>) {
    weapon.add("Улучшение +1")
}

fun main() {
    val sword = mutableListOf("Меч")
    upgradeWeapon(weapon = sword)
    println(sword)
}