package characters

import world.Quest
import world.QuestType

fun main() {
    /*
    val naruto: characters.Hero = characters.Hero()
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана; ${naruto.mp}")
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto.mp = 150
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана; ${naruto.mp}")
    println()
    val sasuke = characters.Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шиноби-отступник"
    sasuke.hp = 120
    sasuke.mp = 180
    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role} \nЗдоровье: ${sasuke.hp} \nМана; ${sasuke.mp}")
    println()
    val godjo = characters.Hero()
    godjo.name = "Сатору годжо"
    godjo.gender = "Мужской"
    godjo.role = "Перекач"
    godjo.hp = 1000
    godjo.mp = 1000
    println("Имя: ${godjo.name} \nПол: ${godjo.gender} \nКласс: ${godjo.role} \nЗдоровье: ${godjo.hp} \nМана; ${godjo.mp}")
    println()
    */
    /*
    val hero = characters.Hero()
    print("Введите имя героя: ")
    hero.name = readln()
    print("Введите пол героя: ")
    hero.gender = readln()
    print("Введите класс героя: ")
    hero.role = readln()
    print("Введите здоровье героя: ")
    hero.hp = readln().toInt()
    print("Введите ману героя: ")
    hero.mp = readln().toInt()
    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role} \nЗдоровье: ${hero.hp} \nМана; ${hero.mp}")
     */
    /*
    val hero = characters.Hero()
    hero.sayHello()
    hero.showStats()
    hero.meditate()
    hero.takeDamage()
     */
    /*
    val hero = characters.Hero()
    hero.name = "Маг"
    hero.hp = 50
    hero.mp = 30
    hero.showStats()
    hero.castSpell()
    hero.castSpell()
    hero.castSpell()
    hero.castSpell()
    hero.showStats()
    hero.heal()
    hero.heal()
    hero.heal()
    hero.showStats()
     */
    /*
    val hero = characters.Hero()
    hero.greet(hero.name)
    hero.greet("Наруто")
     */
    /*
    val hero = characters.Hero()
    hero.takeDamage(30)
    hero.takeDamage(20)
     */
//    fun main() {
//        val hero = Hero(name = "Артур", level = 4)
//
//        val easyQuest = Quest(title = "Сбор трав", duration = 2, reward = 100, difficulty = "Лёгкий")
//        val hardQuest = Quest(title = "Охота на дракона", duration = 10, reward = 1000, difficulty = "Сложный")
//
//        hero.canAcceptQuest(easyQuest)
//        hero.canAcceptQuest(hardQuest)
//    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
//    println(blacksmith.giveQuest())
//    blacksmith.trade()
//
//    val dragon = Boss(name = "Алдуин", hp = 500, element = "Огонь", phaseCount = 4, isFinalBoss = true)
//    dragon.startPhase(phaseNumber = 2)
//    println(dragon.dropLoot())
//    dragon.takeDamage(amount = 150)
//    val enemy: GameCharacter = Enemy(name = "Джин")
//    val hero: GameCharacter = Hero(name = "Наруто")
//    val npc: GameCharacter = NPC(name = "Торговец")
//    (enemy as Enemy).takeDamage(amount = 20)
//    enemy.takeDamage(amount = 20)
//
//    println(enemy.name)

    val trader = Trader(name = "Ральф")

    trader.addQuest(Quest(
        title = "Собрать травы",
        duration = 2,
        reward = 50,
        difficulty = "Лёгкий",
        questType = QuestType.DELIVERY
    ))

    trader.addQuest(Quest(
        title = "Убить волков",
        duration = 3,
        reward = 100,
        difficulty = "Средний",
        questType = QuestType.ELIMINATION
    ))

    trader.showAvailableQuests()

    val selectedQuest = trader.giveQuest(index = 1)
    selectedQuest.describe()
}


