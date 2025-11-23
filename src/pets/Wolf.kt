//package pets.pets
//
//import pets.Pet
//
//class Wolf (
//    name: String
//): Pet(
//    name = name,
//    speed=100,
//    maxHealth = 250
//)
//{
//    val packSize: Int=1
//}
package pets

class Wolf(name: String) : Pet(name = name, speed = 100, maxHealth = 250) {
    val packSize: Int = 5

    override fun makeSound() {
        println("$name воет.")
    }
}