package transport
class Horse(name: String) : Transport(name, speed = 60, capacity = 2) {
    override fun describe() {
        println("Лошадь: $name, Скорость: $speed, Вместимость: $capacity (скакун)")
    }
    override fun move() {
        println("$name скачет по равнинам")
    }
    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}