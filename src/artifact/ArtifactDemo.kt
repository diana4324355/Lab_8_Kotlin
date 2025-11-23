package artifact
fun main() {
    println("Задание 2")
    println()

    val artifacts = listOf<MagicItem>(
        Weapon("Огненный меч", 50, "Rare", "Огонь", false),
        Potion("Зелье здоровья", 30, "Common", 60, true),
        Relic("Эльфийский амулет", 80, "Epic", "Эльфийское", 3),
        Weapon("Ледяной посох", 45, "Epic", "Лёд", true),
        Potion("Эликсир маны", 25, "Rare", 45, false)
    )
    artifacts.forEachIndexed { index, artifact ->
        println("Артефакт ${index + 1}:")
        artifact.describe()
        println("Использование: ${artifact.use()}")

        // Демонстрация многократного использования для реликвии
        if (artifact is Relic) {
            println("Повторное использование: ${artifact.use()}")
            println("Еще раз: ${artifact.use()}")
        }
        println()
    }
    // Демонстрация полиморфизма
    println("демо")
    println("Один список MagicItem, но разное поведение use():")

    artifacts.forEach { artifact ->
        println("${artifact.name}: ${artifact.use()}")
    }
}