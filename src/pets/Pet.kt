//package pets
//open class Pet (
//    val name: String ,
//    val maxHealth: Int ,
//    val speed: Int
//) {
//    fun describe(){
//        println("Питомец: $name , Здоровье: $maxHealth , Скорость: $speed")
//    }
//    fun makeSound(){
//        println("$name поает голос")
//    }
//}
package pets

open class Pet(
    val name: String,
    val speed: Int,
    val maxHealth: Int
) {
    fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
    }

    open fun makeSound() {
        println("$name подаёт голос.")
    }
}