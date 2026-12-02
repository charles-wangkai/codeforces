import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    println(solve(sc.next()))
    sc.close()
}

fun solve(s: String): Int {
    var leftIndex = s.indexOf('[')
    if (leftIndex == -1) return -1

    leftIndex = s.indexOf(':', leftIndex)
    if (leftIndex == -1) return -1

    var rightIndex = s.lastIndexOf(']')
    if (rightIndex == -1) return -1

    rightIndex = s.lastIndexOf(':', rightIndex)
    if (rightIndex == -1) return -1

    if (leftIndex >= rightIndex) return -1

    return s.substring(leftIndex + 1, rightIndex).count { it == '|' } + 4
}