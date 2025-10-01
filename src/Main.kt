import kotlin.random.Random

fun main() {
    println("Выбери: 1 - это камень, 2 - ножницы, 3 - бумага  ")
    val player = readlnOrNull()?.toInt()
    val comp = Random.nextInt(1,4)

    println("игрок выбрал ${choice(player!!)}")
    println("компьютер выбрал ${choice(comp)}")
    println("результат игры - ${game(player, comp)}")
}

fun  game(player : Int, comp : Int): String
{
    return if((player == 1 && comp == 2) || (player == 2 && comp == 3) || (player == 3 && comp == 1))
    {
        "выиграл игрок"
    }
    else if((comp == 1 && player == 2) || (comp == 2 && player == 3) || (comp == 3 && player == 1))
    {
        "выиграл компьютер"
    }
    else
    {
        "ничья"
    }
}

fun choice(a : Int) : String
{
    return if (a == 1)
    {
        "камень"
    }
    else if(a == 2)
    {
        "ножницы"
    }
    else
    {
        "бумага"
    }
}