fun main() {
    while (true) {
        println("Для выхода из программы нажмите 0. ")
        print("Введите номер задачи (1, 2, 3, 4, 5, 6): ")

        var task = readln().toInt()
        println()
        when (task) {
            1 -> {
                println("Приложение подсчитывает количество подряд идущих одинаковых символов во введенной строке.")
                print("Введите строку: ")
                val lineInput = readln() + " "
                var lineOutput = ""

                var count: Int = 1

                for (i in 1 until lineInput.length) {
                    if (lineInput[i] == lineInput[i - 1]) {
                        count++
                    } else {
                        lineOutput += lineInput[i - 1]
                        if (count != 1) {
                            lineOutput += count
                        }
                        count = 1
                    }
                }
                print("Результат: ")
                print(lineOutput)
                println()
                println()
            }


            2 -> {
                println("Приложение подсчитывает количество различных символов во введенной строке.")
                print("Введите строку: ")
                val stroka = readln()
                val sim = arrayListOf<Char>()
                val kol = arrayListOf<Int>()

                for (i in 0 until stroka.length) {
                    val a = stroka[i]
                    var f = false
                    for (j in 0 until kol.size) {
                        if (sim[j] == a) {
                            kol[j]++
                            f = true
                            break
                        }
                    }
                    if (f != true) {
                        sim += a
                        kol += 1
                    }
                }
                for (i in 0 until (kol.size - 1)) {
                    for (j in 0 until (kol.size - i - 1)) {
                        if (sim[j] > sim[j + 1]) {
                            var b = sim[j]
                            sim[j] = sim[j + 1]
                            sim[j + 1] = b

                            var c = kol[j]
                            kol[j] = kol[j + 1]
                            kol[j + 1] = c
                        }
                    }
                }
                for (i in 0 until sim.size) {
                    println("${sim[i]} - ${kol[i]}")
                }
                println()
                println()
            }

            3 -> {
                println("Приложение преобразует введенное натуральное число из 10-ичной системы в двоичную.")
                print("Введите число: ")

                var o = readln().toInt()
                var digit = 0
                var result = ""

                while (o >= 1) {
                    digit = o % 2
                    result += digit
                    o = o / 2
                }

                var r1: String = ""
                for (i in result.length - 1 downTo 0) {
                    r1 += result[i]
                }
                print("Результат: ")
                println(r1)
                println()
                println()
            }


            4 -> {

                println("Приложение узнает результат операции. Введите число1, число2, операцию.")
                var s: String = readln()
                var p: String = ""
                var v: String = ""
                var spac: Int = 0

                for (i in 0 until s.length - 2) {
                    if (s[i] != ' ' && spac == 0) {
                        p += s[i]
                    }

                    if (spac == 1) {
                        v += s[i]
                    }

                    if (s[i] == ' ') {
                        spac++
                    }
                }
                var per = p?.toDoubleOrNull() ?: 0.0
                var vtor = v?.toDoubleOrNull() ?: 0.0
                var ch: Char = s[s.length - 1]
                print("Результат: ")

                when (ch) {
                    '+' -> println(per + vtor)
                    '-' -> println(per - vtor)
                    '*' -> println(per * vtor)
                    '/' -> println(per / vtor)
                }
                println()
                println()
            }

            5 -> {

                println("Приложение, с помощью которго пользователь, введя целое число N и основание степени X узнает, существует ли целочисленный показатель степени Y, для которого выполняется равенство x^y = n.")
                print("Введите N: ")
                var n = readln().toInt()

                print("Введите X: ")
                var x = readln().toInt()

                if (n == 1 && x == 1) {
                    println("Целочисленный показатель от 0 до бесконечности.")
                    break
                } else
                    if (n == 1) {
                        println("Y = 0")
                        break
                    } else if (x == 1) {
                        println("Целочисленный показатель не существует")
                        break
                    } else if (x <= 0) {
                        println("Целочисленный показатель не существует")
                        break
                    }

                var y = 0
                var a = 1
                var o = n
                while (a <= n) {
                    if (a == n) {
                        println("Y = $y")
                        break
                    }
                    y++
                    a *= x
                }

                while (o > 0) {
                    o /= x
                }
                if (o != 0) {
                    println("Y = $y")
                } else {
                    if (a != n) {
                        println("Целочисленный показатель не существует!")
                    }

                }
                println()
                println()
            }

            6 -> {
                println("Приложение из двух введенных цифр выводит нечетное число.")
                print("Введите первое число: ")
                val per = readln().toInt()

                print("Введите второе число: ")
                val vtor = readln().toInt()
                println()
                val n1 = per * 10 + vtor
                val n2 = vtor * 10 + per

                if (n1 % 2 == 0) {
                    if (n2 % 2 == 0) {
                        print("Создать нечетное число невозможно.")
                    } else {
                        print("Нечетное число: $n2")
                    }
                } else {
                    if ((n1 % 2 != 0) and (n2 % 2 != 0)) {
                        println("Нечетное число: $n2")
                    }
                    print("Нечетное число: $n1")
                }
                println()
                println()
            }

            0 -> {
                break
            }
        }
    }
    return
}