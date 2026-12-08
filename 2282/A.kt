import java.util.Scanner
import kotlin.math.abs

fun main() {
    Scanner(System.`in`).use { sc ->
        repeat(sc.nextInt()) {
            val n = sc.nextInt()
            val a = sc.nextInt()
            val b = sc.nextInt()

            println((1..n).maxOf { i -> minOf(abs(i - a), abs(i - b)) })
        }
    }
}