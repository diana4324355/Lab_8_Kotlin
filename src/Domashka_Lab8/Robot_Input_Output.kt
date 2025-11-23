package Domashka_Lab8

import world.Quest
import world.QuestType

class Robot_Input_Output(
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf()
) {

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен в список $name.")
    }
    fun showAvailableQuests() {
        if (quests.isEmpty()) {
            println("У $name нет доступных квестов.")
        } else {
            println("Доступные квесты от $name:")
            quests.forEachIndexed { index, quest ->
                println("${index + 1}. ${quest.title} (${quest.questType.description})")
                println("   Длительность: ${quest.duration} ч., Награда: ${quest.reward} зол.")
                println("   Сложность: ${quest.difficulty}")
            }
        }
    }

    fun giveQuest(index: Int): Quest? {
        return if (index in 1..quests.size) {
            quests[index - 1]
        } else {
            null
        }
    }
    fun removeQuest(index: Int): Quest? {
        return if (index in 1..quests.size) {
            val removedQuest = quests.removeAt(index - 1)
            println("Квест '${removedQuest.title}' удален из списка.")
            removedQuest
        } else {
            println("Неверный номер квеста!")
            null
        }
    }
    fun start() {
        println("Добро пожаловать к торговцу $name!")

        while (true) {
            println("Меню торговца")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Ваш выбор: ")

            when (readln()) {
                "1" -> addQuestFromInput()
                "2" -> showAvailableQuests()
                "3" -> takeQuest()
                "0" -> {
                    println("Выход из меню торговца.")
                    break
                }
                else -> println("Некорректный ввод. Попробуйте снова.")
            }
        }
    }
    private fun addQuestFromInput() {
        println("Добавление нового квеста")

        print("Введите название квеста: ")
        val title = readln()

        print("Введите длительность (часы): ")
        val duration = readln().toIntOrNull() ?: 0

        print("Введите награду (золото): ")
        val reward = readln().toIntOrNull() ?: 0

        print("Введите сложность: ")
        val difficulty = readln()

        println("Введите тип квеста (DELIVERY, ELIMINATION, ESCORT, EXPLORE, BOSSFIGHT): ")
        val typeInput = readln().uppercase()

        val questType = when (typeInput) {
            "DELIVERY" -> QuestType.DELIVERY
            "ELIMINATION" -> QuestType.ELIMINATION
            "ESCORT" -> QuestType.ESCORT
            "EXPLORE" -> QuestType.EXPLORE
            "BOSSFIGHT" -> QuestType.BOSSFIGHT
            else -> {
                println("Неизвестный тип квеста. Установлен тип DELIVERY по умолчанию.")
                QuestType.DELIVERY
            }
        }
        val newQuest = Quest(title, duration, reward, difficulty, questType)
        addQuest(newQuest)
    }

    private fun takeQuest() {
        if (quests.isEmpty()) {
            println("Нет доступных квестов для взятия.")
            return
        }
        showAvailableQuests()
        print("Введите номер квеста для взятия: ")
        val index = readln().toIntOrNull()

        if (index == null || index !in 1..quests.size) {
            println("Некорректный номер квеста!")
        } else {
            val takenQuest = removeQuest(index)
            if (takenQuest != null) {
                println("Вы взяли квест: ${takenQuest.title}")
                println("Удачи в выполнении!")
            }
        }
    }
}