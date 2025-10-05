//9
fun sum(a: Int, b: Int): Int {
    return a + b
}

fun sum(a: Double, b: Double): Double {
    return a + b
}

fun sum(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

fun sum(a: Int, b: Double): Double {
    return a + b
}

fun sum(a: Double, b: Int): Double {
    return a + b
}

fun main() {
    val a = sum(a = 1, b = 2)
    val b = sum(a = 1.5, b = 2.5)
    val c = sum(a = 1, b = 2, c = 3)
    val d = sum(a = 2, b = 1.5)
    val e = sum(a = 1.5, b = 2)
    attack()
    attack(enemy = "Гоблин")
    attack(enemy = "Дракон", damage = 50)
    attacka(target = "Орк")
    attackaa(targetId = 1001)
    usePotion(name = "Лечебное", power = 50)
    usePotion1(power = 30, name = "Магическое") // Использовано Магическое (+30 MP)

}

fun attack() {
    println("Атака по воздуху!")
}

fun attack(enemy: String) {
    println("Атакован $enemy!")
}

fun attack(enemy: String, damage: Int) {
    println("Атакован $enemy с уроном $damage HP!")
}

fun attacka(target: String) {
    println("Атакован $target!")
}

fun attackaa(targetId: Int) {
    println("Атакован враг с ID $targetId!")
}

fun usePotion(name: String, power: Int) {
    println("Использовано $name (+$power HP)")
}

fun usePotion1(power: Int, name: String) {
    println("Использовано $name (+$power MP)")
}