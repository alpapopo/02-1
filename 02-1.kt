fun main() {
    print("Введите строку: ")
    val s = readLine()!!

    val result = StringBuilder()
    var current = s[0]
    var count = 1

    for (i in 1 until s.length) {
        if (s[i] == current) {
            count++
        } else {
            result.append(current)
            if (count > 1) result.append(count)
            current = s[i]
            count = 1
        }
    }

    result.append(current)
    if (count > 1) result.append(count)

    println(result)
}