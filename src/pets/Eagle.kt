//package pets
//
//class Eagle (
//    name:String
//): Pet(
//    name = name,
//    speed=80,
//    maxHealth = 150
//){
//    val flightHeight: Int = 1
//}
package pets

class Eagle(name: String) : Pet(name = name, speed = 250, maxHealth = 50) {
    val flightHeight: Int = 1000

    override fun makeSound() {
        println("$name кричит.")
    }
}