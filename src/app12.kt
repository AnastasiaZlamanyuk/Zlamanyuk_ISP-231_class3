//12
fun applyEffect(effect: (Int) -> Int) {
    val health = 100
    println("Новое здоровье: ${effect(health)}")
}

fun onEvent(eventType: String, action: (String) -> Unit) {
    println("Событие: $eventType")
    action(eventType)
}

fun main() {
    applyEffect { it + 20 }
    applyEffect { it - 50 }
    onEvent(eventType = "Дождь") {
        println("Игрок получает эффект 'Мокрый'")
    }
}