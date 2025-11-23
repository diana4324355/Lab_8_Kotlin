package Domashka_Lab8

import world.Quest
import world.QuestType

fun main() {
    val quest1 = Quest(
        title = "Пойти в колледж",
        duration = 8,
        reward = 100,
        difficulty = "Легкий",
        questType = QuestType.DELIVERY
    )
    val quest2 = Quest(
        title = "Сделать лабы по Kotlin",
        duration = 4,
        reward = 150,
        difficulty = "Средний",
        questType = QuestType.ELIMINATION
    )
    val quest3 = Quest(
        title = "Сделать лабы по Шарпам",
        duration = 5,
        reward = 140,
        difficulty = "Средний",
        questType = QuestType.ESCORT
    )
    val quest4 = Quest(
        title = "Сделать лабы по Блендеру",
        duration = 6,
        reward = 120,
        difficulty = "Высокий",
        questType = QuestType.EXPLORE
    )
    val quest5 = Quest(
        title = "Сделать лабы по внедрению",
        duration = 3,
        reward = 90,
        difficulty = "Легкий",
        questType = QuestType.BOSSFIGHT
    )
    val quest6 = Quest(
        title = "Сделать лабы по РПМ",
        duration = 7,
        reward = 130,
        difficulty = "Высокий",
        questType = QuestType.EXPLORE
    )
    println("Метод discribe")
    quest1.describe()
    quest2.describe()
    quest3.describe()
    quest4.describe()
    quest5.describe()
    quest6.describe()


    println("Vtnjl printinfo")
    quest1.printInfo()
    println()
    quest2.printInfo()
    println()
    quest3.printInfo()
    println()
    quest4.printInfo()
    println()
    quest5.printInfo()
    println()
    quest6.printInfo()


    println("Квесты Explore")
    printOnlyExploreQuests(listOf(quest1, quest2, quest3, quest4, quest5, quest6))
}



fun printOnlyExploreQuests(quests: List<Quest>) {
    val exploreQuests = quests.filter { it.questType == QuestType.EXPLORE }

    exploreQuests.forEach { quest ->
        println("- ${quest.title}")
        quest.describe()
        println()
    }
}