package world



enum class QuestType (val description: String) {
    DELIVERY ("Доставка предмета"),
    ELIMINATION("Устранение врага"),
    ESCORT("Сопровождение персонажа"),
    EXPLORE("Иследжование территории"),
    BOSSFIGHT("Битвва с боссом")
}