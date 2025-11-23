//package pets
//
//class Bear (
//    name: String
//): Pet(
//    name = name,
//    speed=50,
//    maxHealth = 550
//){
//    val strenght: Int = 1
//}

package pets

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550) {
    val strength: Int = 350

    override fun makeSound() {
        println("$name рычит.")
    }
}