package world

class Contract(
    title:String,
    val clientName: String,
    val taskDescription: String,
    reward: Int,
    val isUrgent: Boolean = false
) : Mission(title,reward){


//    fun printContractInfo() {
//        println("Заказчик: $clientName")
//        println("Задача: $taskDescription")
//        println("Награда: $reward монет")
//        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
override fun describe() {
    val urgency = if (isUrgent) "СРОЧНО" else "Обычный"
    println("Контракт от $clientName: $taskDescription ($urgency), награда: $reward")
    }
}