open class Pirozhnoe {
    var nazvanie: String = ""
    var testo: String = ""
    var krem: String = ""
    var ves: Int = 0
    var kalorii: Int = 0
    var cena: Double = 0.0
    constructor(
        nazvanie: String,
        testo: String,
        krem: String,
        ves: Int,
        kalorii: Int,
        cena: Double,
    )
    {
        this.nazvanie = nazvanie
        this.testo = testo
        this.krem = krem
        this.ves = ves
        this.kalorii = kalorii
        this.cena = cena
    }
    constructor() : this("", "", "", 0,0,0.0)

    fun show() {
        println("Пирожное: $nazvanie")
        println("Тесто: $testo")
        println("Крем: $krem")
        println("Вес: $ves г")
        println("Калории: $kalorii")
        println("Цена: $cena руб")
    }
    fun cenaza100(): Double{
        return (cena / ves) * 100
    }
    fun dieta(): Boolean{
        return kalorii < 300
    }
}