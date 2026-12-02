import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)

    repeat(sc.nextInt()) {
        val h = sc.nextInt()
        val m = sc.nextInt()
        println(24 * 60 - (h * 60 + m))
    }

    sc.close()
}