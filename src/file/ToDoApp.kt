package file

import java.io.File

fun main() {
    val file = File("ToDo.txt")
    while (true) {
        println("\n=== МЕНЮ ЗАДАЧ ===")
        println("1 - Добавить задачу")
        println("2 - Показать все задачи")
        println("3 - Удалить задачу")
        println("0 - Выход")
        println("Выберете дейсвтие:  ")

        when (readln()) {
            "1" -> {
                print("Введите новую задачу: ")
                val task = readln()
                file.appendText("$task\n")
                println("Задача добавлена")
            }

            "2" -> {
                println("Все задачи: ")
                if (file.exists() && file.readLines().isNotEmpty()) {
                    file.readLines().forEachIndexed { index, task ->
                        println("${index + 1}.$task")
                    }
                } else {
                    println("! Список задач пуст")
                }
            }

            "3" -> {
                val tasks = file.readLines().toMutableList()
                if (tasks.isEmpty()){
                    println("Список задач пуст.")
                } else {
                    println("Задачи для удаления: ")
                    tasks.forEachIndexed{index, task -> println("${index + 1}.$task")}
                }
                print("Введите номер задачи для удаления: ")
                val num= readln().toIntOrNull()
                if (num == null || num !in 1 .. tasks.size){
                    println("Некорректный номер.")
                } else {
                    val removed = tasks.removeAt(index=num - 1)
                    file.writeText("")// очищаем
                    tasks.forEach{file.appendText("$it\n")}
                    println("Задача \"$removed\" удалена.")
                }
            }

            "0" -> {
                println("Выход из программы.")
                break
            }

            else -> println("Некорректный ввод. Попробуйте снова.")
        }
    }


//    println("Добро пожаловать в приложение туду")
//    while (true){
//        print("Введите задачу  (введите 0 для выхода): ")
//        val userInput = readln()
//        if(userInput == "0") break
//        else {
//            file.appendText("$userInput\n")
//            println("Информация сохранена")
//        }
//    }
//    println("\n Ваш список задач: ")
//    println(file.readText())
//    val file = File("demo.txt")
//    val lines = file.readLines()
//    for((index , line ) in lines.withIndex()) {
//        println("${index+1}: $line")
//    }
//    file.appendText("Новая строка\n")
//    println(file.readText())
//    println("Создаем файл: ")
//    file.writeText("Hello\n")
//    println("Файл содержит: ")
//    println(file.readText())


}