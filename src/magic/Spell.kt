package magic

//class Spell {
//    val name: String
//    val width: Int
//    val height: Int
//    val symbol: String
//
//    constructor(name: String, width: Int, height: Int, symbol: String) {
//        this.name = name
//        this.width = width
//        this.height = height
//        this.symbol = symbol
//    }
//
//    constructor(name: String, size: Int, symbol: String) {
//        this.name = name
//        this.width = size
//        this.height = size
//        this.symbol = symbol
//    }
//    constructor() {
//        this.name = ""
//        this.width = 0
//        this.height = 0
//        this.symbol = ""
//    }
//
//    fun cast() {
//        println("Кастуем $name!")
//        repeat(height) {
//            repeat(width) {
//                print(symbol)
//            }
//            println()
//        }
//    }
//}
//class Spell {
//    val name: String
//    val width: Int
//    val height: Int
//    val symbol: String
//    constructor(name: String, width: Int, height: Int, symbol: String) {
//        this.name = name
//        this.width = width
//        this.height = height
//        this.symbol = symbol
//    }
//
//    constructor(name: String, size: Int, symbol: String) : this(name, width = size, height = size, symbol)
//
//    constructor() : this(name = "", width = 0, height = 0, symbol = "")
//
//    fun cast() {
//        println("Кастуем $name!")
//        repeat(height) {
//            repeat(width) {
//                print(symbol)
//            }
//            println()
//        }
//    }
//}
//class Spell(
//    val name: String = "",
//    val width: Int = 0,
//    val height: Int = 0,
//    val symbol: String = ""
//) {
//
//    constructor(name: String, size: Int, symbol: String) : this(name, width = size, height = size, symbol)
//
//
//    constructor() : this(name = "", width = 0, height = 0, symbol = "")
//
//    fun cast() {
//        println("Кастуем $name!")
//        repeat(height) {
//            repeat(width) {
//                print(symbol)
//            }
//            println()
//        }
class Spell(
    name: String,
    val width: Int = 0,
    val height: Int = 0,
    symbol: String
) : MagicEffect(name, symbol, duration = 10) {

    constructor(name: String, size: Int, symbol: String) : this(name, size, size, symbol)

    fun cast() {
        println("Кастуем $name!")
        if (width > 0 && height > 0) {
            repeat(height) {
                repeat(width) {
                    print(symbol)
                }
                println()
            }
        } else {
            println("Заклинание не имеет эффекта!")
        }
    }

    fun ara(): Int {
        return width * height
    }

    fun description(): String {
        return "Заклинание $name занимает область ${width}x$height и использует символ $symbol"
    }fun area(): Int {
        return width * height
    }

}

