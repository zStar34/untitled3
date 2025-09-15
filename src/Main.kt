fun main() {
    print("Введите 1-ое число: ")
    val chast01 = readln()
    print("Введите 2-ое число: ")
    val chast02 = readln()

    var chetnechet = false

    val glue01 = chast01 + chast02
    if (glue01.toInt() % 2 == 1) {
        println("Нечётное число - $glue01 ")
        chetnechet = true
    }
    val glue02 = chast02 + chast01
    if (glue02.toInt() % 2 == 1) {
        println("Нечётное число - $glue02 ")
        chetnechet = true
    }
    if (!chetnechet) {
        println("Нечётное число невозможно создать")
    }
}