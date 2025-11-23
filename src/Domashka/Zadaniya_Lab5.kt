package Domashka//Задание1
//class Domashka.Weapon {
//    var name: String = "Оружие"
//    var damage: Int = 10
//    var durability: Int = 100
//    var type: String = "Обычное"
//
//    fun showInfo() {
//        println("Оружие: $name")
//        println("Урон: $damage")
//        println("Прочность: $durability")
//        println("Тип: $type")
//    }
//    fun use() {
//        durability -= 10
//        if (durability <= 0) {
//            println("Оружие сломано!")
//        }
//    }
//    fun upgrade(bonus: Int) {
//        damage += bonus
//    }
//}

//Задание2
//class Domashka.Student {
//    var name: String = "Иван"
//    var age: Int = 18
//
//    init {
//        println("Создан студент")
//    }
//
//    fun introduce() {
//        println("Меня зовут $name, мне $age лет")
//    }
//
//    fun haveBirthday() {
//        age += 1
//        println("$name празднует день рождения! Теперь ему $age лет")
//    }
//}
//Задание3
//class Domashka.Group {
//    var groupName: String = "Без названия"
//    var students: MutableList<Domashka.Student> = mutableListOf()
//
//    init {
//        println("Создана группа")
//    }
//
//    fun addStudent(student: Domashka.Student) {
//        students.add(student)
//        println("Студент ${student.name} добавлен в группу $groupName")
//    }
//
//    fun listStudents() {
//        println("Студенты группы $groupName:")
//        for (student in students) {
//            student.introduce()
//        }
//    }
//
//    fun celebrateBirthdays() {
//        println("В группе $groupName празднуют дни рождения!")
//        for (student in students) {
//            student.haveBirthday()
//        }
//    }
//}

//Задание4
//class Domashka.GeometryCalculator {
//
//    fun rectangleInfo(width: Int, height: Int) {
//        val perimeter = 2 * (width + height)
//        val area = width * height
//
//        println("Прямоугольник $width x $height:")
//        println("Периметр: $perimeter")
//        println("Площадь: $area")
//
//        if (perimeter == area) {
//            println("Удивительно! Периметр равен площади!")
//        }
//    }
//
//    fun triangleInfo(side1: Int, side2: Int, side3: Int) {
//        val perimeter = side1 + side2 + side3
//
//        val sides = listOf(side1, side2, side3).sorted()
//        val isRightTriangle = sides[0] * sides[0] + sides[1] * sides[1] == sides[2] * sides[2]
//
//        println("Треугольник со сторонами: $side1, $side2, $side3")
//        if (isRightTriangle) {
//            println("Это прямоугольный треугольник!")
//        } else {
//            println("Это не прямоугольный треугольник")
//        }
//        println("Периметр: $perimeter")
//    }
//
//    fun circleInfo(radius: Double) {
//        val circumference = 2 * Math.PI * radius
//        val area = Math.PI * radius * radius
//
//        println("Окружность с радиусом $radius:")
//        println("Длина окружности: $circumference")
//        println("Площадь круга: $area")
//    }
//}
