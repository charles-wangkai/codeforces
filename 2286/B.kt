import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)

    repeat(sc.nextInt()) {
        val s = sc.next()
        println(if (solve(s)) "Yes" else "No")
    }

    sc.close()
}

fun solve(s: String): Boolean {
    val minCh = s.min().code
    val maxCh = s.max().code

    return maxCh - minCh + 1 == s.length &&
        (minCh..maxCh).all { ch -> s.indexOf(ch.toChar()) >= 0 }
}