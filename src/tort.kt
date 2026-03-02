class Tort : Pirozhnoe {
    var etazhi: Int = 0
    var decor: String = ""
    constructor (
    nazvanie: String,
    testo: String,
    krem: String,
    ves: Int,
    kalorii: Int,
    cena: Double,
    etazhi: Int,
    decor: String,
)  {
    this.nazvanie = nazvanie
    this.testo = testo
    this.krem = krem
    this.ves = ves
    this.kalorii = kalorii
    this.cena = cena
    this.etazhi = etazhi
    this.decor = decor
    }

    constructor() : this("", "", "", 0,0,0.0,0,"")
    fun cenacusok(kuski: Int): Double {
        return cena/kuski
    }
    fun przdnik(): Boolean {
        return decor != "" && etazhi >= 2
    }
    fun rekomend () : Int {
        return ves / 150
    }
}