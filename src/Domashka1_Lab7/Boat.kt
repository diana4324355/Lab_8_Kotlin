package transport
class Boat(name: String) : Transport(name, speed = 40, capacity = 6) {
    override fun describe() {
        println("Лодка: $name, Скорость: $speed, Вместимость: $capacity")
    }
    override fun move() {
        println("$name плывёт по воде")
    }
    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}