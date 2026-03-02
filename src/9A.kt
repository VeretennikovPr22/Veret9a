fun main() {
    println("Количество пироженых")
    val count = readln().toInt()

    val pirozhnoe = arrayListOf<Tort>(count)

    for (i in 0 until count)
    {
        println("Pirozhenoe N${i+1}")

        println("Это торт?")
        val isTort = readln()
        if(isTort.lowercase() == "да"){
            println("Введите название торта - ")
            pirozhnoe[i].nazvanie = readln()

            println("Введите тип теста - ")
            pirozhnoe[i].testo = readln()

            println("Введите тип крема - ")
            pirozhnoe[i].krem = readln()

            println("Введите вес (в граммах) - ")
            pirozhnoe[i].ves = readln().toInt()
            if (pirozhnoe[i].ves < 0)
            {
                println("Вес не может быть 0 или отрицательно")
            }

            println("Введите калорийность - ")
            pirozhnoe[i].kalorii = readln().toInt()
            if (pirozhnoe[i].kalorii < 0)
            {
                println("Каллории не может быть 0 или отрицательно")

            }
            println("Введите цену - ")
            pirozhnoe[i].cena = readln().toDouble()
            if (pirozhnoe[i].cena < 0)
            {
                println("Цена не может быть  0 или отрицательно")
            }

            println("Введите количество этажей - ")
            pirozhnoe[i].etazhi = readln().toInt()
            if (pirozhnoe[i].etazhi < 0)
            {
                println("Кол-во не может быть  0 или отрицательно")
            }
            println("Введите декор - ")
            pirozhnoe[i].decor = readln()

            val t = Tort(nazvanie, testo, krem, ves, kalorii, cena, etazhi,decor)
            pirozhnoe[i] = t
        }
        else

        {

    println("Введите название пироженого - ")
    pirozhnoe[i].nazvanie = readln()

    println("Введите тип теста - ")
    pirozhnoe[i].testo = readln()

    println("Введите тип крема - ")
    pirozhnoe[i].krem = readln()

    println("Введите вес (в граммах) - ")
    pirozhnoe[i].ves = readln().toInt()
if (pirozhnoe[i].ves < 0)
{
    println("Вес не может быть 0 или отрицательно")
}

    println("Введите калорийность - ")
    pirozhnoe[i].kalorii = readln().toInt()
    if (pirozhnoe[i].kalorii < 0)
    {
        println("Каллории не может быть 0 или отрицательно")

    }
    println("Введите цену - ")
    pirozhnoe[i].cena = readln().toDouble()
    if (pirozhnoe[i].cena < 0)
    {
        println("Цена не может быть  0 или отрицательно")
    }
    println("\nИнформация о пирожном - ")
    pirozhnoe[i].show()
}

fun <T> arrayListOf(elements: Int): ArrayList<T> {







