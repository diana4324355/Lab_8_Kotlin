//package pets
//
//class Cat (
//    name: String
//): Pet (
//    name = name,
//    speed=80,
//    maxHealth = 150
//)
//{
//    val stealthLevel: Int=0
//}

package pets

class Cat(name: String) : Pet(name = name, speed = 80, maxHealth = 150) {
    val stealthLevel: Int = 90

    override fun makeSound() {
        println("$name мяукает.")
    }
}