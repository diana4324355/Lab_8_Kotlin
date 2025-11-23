package world

fun main() {
//    val quest = Quest(
//        "Сопровождение торговца",
//        4,
//        120,
//        "Средняя",
//        QuestType.ESCORT
//    )
//    quest.printInfo()
//    val quest = world.Quest()
//
//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду (в монетах): ")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()
//
//    quest.title = title
//    quest.duration = duration
//    quest.reward = reward
//    quest.difficulty = difficulty
//
//    println("Название квеста: ${quest.title} Время выполнения: ${quest.duration} Награда: ${quest.reward} золотых Уровень сложности: ${quest.difficulty}")
//
//    quest.printInfo()
//
//    quest.init(title, duration, reward, difficulty)
//
//    quest.init(
//        title = "Охота на тролля",
//        reward = 500,
//        duration = 3,
//        difficulty = "Средний"
//    )

//    val quests = mutableListOf<Quest>()
//
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//
//        print("Название: ")
//        val qTitle = readln()
//        print("Время (ч): ")
//        val qDuration = readln().toInt()
//        print("Награда: ")
//        val qReward = readln().toInt()
//        print("Сложность: ")
//        val qDifficulty = readln()
//
//        // Правильный способ - создание через конструктор
//        val q = Quest(qTitle, qDuration, qReward, qDifficulty)
//        quests.add(q)
//        println()
//    }
//
//    println("Все доступные квесты:")
//    for (q in quests) {
//        q.printInfo()
//    val quest = Quest(title = "Побег из замка", duration = 5, reward = 700, difficulty = "Сложный")
//    println("Квест сложный? ${quest.isHard()}")
//    val easyQuest = Quest(title = "Сбор трав", duration = 2, reward = 100, difficulty = "Лёгкий")
//    println("Квест сложный? ${easyQuest.isHard()}")
//    }
//    val quest=Quest("Поиск артефакта",3,800,"Средний")
//    val contract = Contract("Защита каравана" ,"Гильдия купцов","Охрана груза",1200)
//    val special0p = SpecialOperation("Операция 'тень'", 2500,2,true)
//    println("Информация о квесте:")
//    println("название: ${quest.title},Награда: ${quest.reward}")
//    println("\nИнформация о контракте:")
//    println("Название: ${contract.title},Заказчик: ${contract.clientName}")
//    println("\nИнформация о спецоперации:")
//    println("Название: ${special0p.title}")
//    special0p.showReward()
//    val missions = listOf<Mission>(
//        Quest("Охота на монстров", 3 , 600 , "Средний"),
//        SpecialOperation("Ночной рейд" , 1500 , 2 , true ),
//        Contract("Соправождение каравана", "Гильдия торговцеы" ,
//            "Доставить груз через лес", 800 , true )
//
//    )
//
//    for (mission in missions) {
//        mission.describe()
//        println("Высокая награда? ${if (mission.isHighReward()) "Да" else "Нет"}")
//        println()
  //  }
    val escortQuest = Quest(
        title = "Сопроводи торговца до деревни",
        duration = 4,
        reward = 120,
        difficulty = "Средний",
        questType = QuestType.ESCORT
    )
    escortQuest.printInfo()
}
