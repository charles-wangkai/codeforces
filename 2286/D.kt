import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    val t = sc.nextInt()

    repeat(t) {
        val n = sc.nextInt()
        val m = sc.nextInt()
        val k = sc.nextInt()
        println(solve(n, m, k))
    }

    sc.close()
}

fun solve(n: Int, m: Int, k: Int): Int {
    val first = minOf(m, n / k)
    val second = (m - first + k - 2) / (k - 1)
    return first - second
}