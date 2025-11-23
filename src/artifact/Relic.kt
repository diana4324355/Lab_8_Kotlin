package artifact
class Relic(
    name: String,
    power: Int,
    rarity: String,
    val origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        println("Происхождение: $origin")
        println("Заряды: $charges")
    }

    override fun use(): String {
        return if (charges > 0) {
            charges--
            "Использован $name. Осталось зарядов: $charges"
        } else {
            "$name разряжен"
        }
    }
}