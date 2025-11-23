package transport

class Teleport(name: String) : Transport(name, speed = 1000, capacity = 1) {
    override fun describe() {
        println("Телепорт: $name, Скорость: $speed, Вместимость: $capacity")
    }
    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }
    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}