package Domashka2

class Location(
    val name: String = "Неизвестная локация",
    val dangerLevel: String = "Низкий",
    val requiredLevel: Int = 1
) {
    fun isDangerous(): Boolean {
        return dangerLevel == "Высокий"
    }
    fun printInfo() {
        println("Локация: $name | Уровень опасности: $dangerLevel | Требуемый уровень: $requiredLevel")
        println("Опасная: ${if (isDangerous()) "Да" else "Нет"}")
    }
}