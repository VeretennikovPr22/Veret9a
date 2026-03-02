fun main() {
    println("Программа Пирожные")
    println("Сколько пирожных хотите добавить?")
    val count = readln().toInt()

    val pirozhnie = mutableListOf<Pirozhnoe>()

    for (i in 1..count) {
        println("\nПирожное №$i")
        val p = vvodPirozhnoe()
        pirozhnie.add(p)
    }

    println("\nВсе пирожные:")
    for (p in pirozhnie) {
        p.show()
    }
}
