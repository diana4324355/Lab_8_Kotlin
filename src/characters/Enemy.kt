package characters

open class Enemy(
    name: String,
    hp: Int = 0,
    element: String = "Нейтральный",
    val aggressionLevel: Int = 1
) : GameCharacter(name, hp, element) {

    fun takeDamage(amount: Int) {
        hp -= amount
        println("$name получает $amount урона!")
        println("Осталось HP врага: $hp")
    }

    fun isStrong(): Boolean {
        return hp > 100
    }

    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное здоровье"
        }

        return when {
            hp <= 50 -> "Низкий"
            hp <= 150 -> "Средний"
            else -> "Высокий"
        }
    }
    fun calculatePower(): Int {
        return hp * aggressionLevel
    }

    fun printEnemyInfo() {
        println("Враг: $name")
        println("Здоровье: $hp")
        println("Стихия: $element")
        println("Уровень агрессии: $aggressionLevel")
        println("Сила врага: ${calculatePower()}")
        println("Уровень угрозы: ${getThreatLevel()}")
        println("Сильный враг: ${if (isStrong()) "Да" else "Нет"}")
    }
}