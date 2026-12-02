import java.util.Scanner

data class Query(
    val type: Char,
    val arg1: Int,
    val arg2: Int
)

fun main() {
    val sc = Scanner(System.`in`)
    val n = sc.nextInt()
    val queries = Array(n) {
        Query(
            sc.next()[0],
            sc.nextInt(),
            sc.nextInt()
        )
    }

    println(solve(queries))
    sc.close()
}

fun solve(queries: Array<Query>): String {
    var lowerMax = -1
    var upperMax = -1
    val result = mutableListOf<String>()

    for (query in queries) {
        if (query.type == '+') {
            lowerMax = maxOf(lowerMax, minOf(query.arg1, query.arg2))
            upperMax = maxOf(upperMax, maxOf(query.arg1, query.arg2))
        } else {
            val lowerLimit = minOf(query.arg1, query.arg2)
            val upperLimit = maxOf(query.arg1, query.arg2)

            result += if (lowerMax <= lowerLimit && upperMax <= upperLimit) "YES" else "NO"
        }
    }

    return result.joinToString("\n")
}