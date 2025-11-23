//package pets
//
//import pets.pets.Wolf
//
//fun main(){
//    val wolf = Wolf("fff")
//    println(wolf.packSize);
//    val pets = listOf(
//        Wolf(name = "Фенфир"),
//        Cat(name = "Тайсон") ,
//        Eagle(name = "Скайволкер"),
//        Bear(name = "Белый")
//    )
//    for (pet in pets){
//        pet.describe()
//        pet.makeSound()
//        println()
//    }
//
//}
package pets

fun main() {
    val pets = listOf<Pet>(
        Wolf(name = "Фенрир"),
        Cat(name = "Мурзик"),
        Eagle(name = "Скайвинд"),
        Bear(name = "Балу")
    )

    for (pet in pets) {
        pet.describe()
        pet.makeSound()
        println()
    }
}