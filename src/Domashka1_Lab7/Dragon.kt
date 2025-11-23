package transport
class Dragon(name: String) : Transport(name, speed = 120, capacity = 3) {
    override fun describe() {
        println("Дракон: $name, Скорость: $speed, Вместимость: $capacity")
    }
    override fun move() {
        println("$name летит высоко над землёй")
    }
    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}