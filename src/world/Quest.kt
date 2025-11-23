package world
//class Quest {
//    var title: String = "Безымянное задание"
//    var duration: Int = 1
//    var reward: Int = 100
//    var difficulty: String = "Лёгкий"
//
//    fun printInfo()
//    {
//        println("Название квеста: ${this.title}" +
//                " Время выполнения: ${this.duration} " +
//                "Награда: ${this.reward} " +
//                "золотых Уровень сложности: ${this.difficulty}")
//    }
//
//    fun init(title: String, duration: Int, reward: Int, difficulty: String)
//    {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }
//    class Quest {
//        val title: String
//        val duration: Int
//        val reward: Int
//        val difficulty: String
//
//        // Конструктор вместо метода init
//        constructor(title: String, duration: Int, reward: Int, difficulty: String) {
//            this.title = title
//            this.duration = duration
//            this.reward = reward
//            this.difficulty = difficulty
//        }
//
//        fun printInfo() {
//            println("Название квеста: ${this.title} Время выполнения: ${this.duration} Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty}")
//        }
//        class Quest(
//            val title: String,
//            val duration: Int,
//            val reward: Int,
//            val difficulty: String
//        ) {
//            fun printInfo() {
//                println("Название квеста: ${this.title} Время выполнения: ${this.duration} Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty}")
//                fun isHard(): Boolean {
//                    return difficulty.lowercase() == "сложный"
//class Quest(
//    title: String,
//    val duration: Int,
//    reward: Int,
//    val difficulty: String,
//    val questType: QuestType
//) : Mission(title,reward){
//    fun printInfo() {
//        println("Название квеста: ${this.title} Время выполнения: ${this.duration} " +
//                "Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty} , " +
//                "Тип квеста: ${questType.description}")
//    }
class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType // <-- новое поле
) : Mission(title, reward) {

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}") // добавляем вывод
    }

    fun printInfo() {
        println("Название квеста: $title")
        println("Тип квеста: ${questType.description}")
        println("Время выполнения: $duration ч.")
        println("Награда: $reward золотых")
        println("Уровень сложности: $difficulty")
    }
//
//    fun isHard(): Boolean {
//        return difficulty.lowercase() == "сложный"
//    }
//    fun goldPerHour(): Int {
//        // Проверка на отрицательные значения
//        if (duration < 0 || reward < 0) {
//            println("Ошибка: длительность и награда не могут быть отрицательными!")
//            return 0
//        }
//
//        if (duration == 0) return 0
//        return reward / duration
//override fun describe() {
//    println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
//}
//    fun goldPerHour(): Int {
//        require(duration >= 0) { "Длительность не может быть отрицательной!" }
//        return if (duration == 0) 0 else reward / duration
//    }
//    fun isHard(): Boolean {
//        return difficulty.lowercase() == "сложный"
//    }
}

//}