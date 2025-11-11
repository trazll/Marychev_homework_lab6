class Item(
    val name: String,
    val type: String,
    val value: Int = 0
) {
    constructor(name: String, type: String) : this(name, type, 0)

    fun printInfo() {
        println("Предмет: $name, Тип: $type, Стоимость: $value")
    }
}
fun main() {
    val sword = Item("Меч", "оружие", 1000)
    val potion = Item("Зелье маны", "зелье")
    sword.printInfo()
    potion.printInfo()
}
