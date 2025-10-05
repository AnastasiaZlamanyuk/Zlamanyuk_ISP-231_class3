//3
fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
    println("Имя: $name | Уровень: $level | Класс: $classType")
}

fun main() {
    createCharacter(name = "Араrорн", level = 10, classType = "Рыцарь")
    createCharacter(name = "Леголас", level = 5)
    createCharacter(name = "Гэндальф")
}