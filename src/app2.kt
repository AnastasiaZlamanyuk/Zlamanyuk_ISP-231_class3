//2
fun main() {
    showChatMessage(text = "Привет, рыцарь!")
    showChatMessage(text = "Враг приближается!")
    showPlayerStats(name = "Aragorn", health = 100)
    showPlayerStats(name = "Legolas", health = 85)
}

fun showChatMessage(text: String) {
    println(text)
}

fun showPlayerStats(name: String, health: Int) {
    println("Игрок: $name | Здоровье: $health HP")
}