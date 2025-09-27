fun main() {
    //Задача 1
    println("Задача 1: ")
    print("Введите строку: ")
    var str = readln()
    if (!str.isEmpty()) {
        var curChar: Char = str[1]
        var count: Int = 1
        for (i in 1..str.length - 1) {
            if (curChar == str[i]) {
                count += 1
            } else {
                if (count != 1) {
                    print("$curChar$count")
                } else {
                    print("$curChar")
                }
                count = 1
                curChar = str[i]
            }
        }
        if (count != 1) {
            print("$curChar$count")
        } else {
            print("$curChar")
        }
    }
    else {
        println("Строка пустая")
    }

    //Задача 2
    println("\nЗадача 2: ")
    print("Введите строку: ")
    str = readln()
    if (!str.isEmpty()) {
        var countChars = mutableMapOf<Char, Int>()
        for (i in 1..str.length - 1) {
            countChars[str[i]] = countChars.getOrDefault(str[i], 0) + 1
        }
        for ((k, v) in countChars) {
            println("$k - $v")
        }
    }
    else {
        println("Строка пустая")
    }

    //Задача 3
    println("\nЗадача 3: ")
    print("Введите десятичное число: ")
    var num : Int = readln().toInt()
    println(num.toString(2))

    //Задача 4
    println("Задача 4: ")
    print("Введите число A: ")
    var numA : Float = readln().toFloat()
    print("Введите число B: ")
    var numB : Float = readln().toFloat()
    print("Введите операцию (+ - * /): ")
    var oper : String = readln()
    when(oper) {
        "+" -> println("$numA $oper $numB = "+(numA+numB).toString())
        "-" -> println("$numA $oper $numB = "+(numA-numB).toString())
        "*" -> println("$numA $oper $numB = "+(numA*numB).toString())
        "/" -> println("$numA $oper $numB = "+(numA/numB).toString())
    }
    //Сделал первые 4 задачи
}