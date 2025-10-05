//4
fun createItem(name: String, price: Int, isMagic: Boolean = false) {
    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
}

fun main() {
    createItem(name = "Меч", price = 50)
    createItem(price = 200, name = "Зелье")
    createItem(name = "Посох", isMagic = true, price = 150)
}