import java.util.Scanner
import java.util.TreeMap

fun main() {
    val sc = Scanner(System.`in`)
    val n = sc.nextInt()
    val a = IntArray(n) { sc.nextInt() }

    println(solve(a))
    sc.close()
}

fun solve(a: IntArray): Int {
    val numberToCount = TreeMap<Int, Int>()

    for (number in a) {
        increase(numberToCount, number)
    }

    return minOf(
        getInstabilityAfterRemove(numberToCount, numberToCount.firstKey()),
        getInstabilityAfterRemove(numberToCount, numberToCount.lastKey())
    )
}

fun getInstabilityAfterRemove(
    numberToCount: TreeMap<Int, Int>,
    number: Int
): Int {
    decrease(numberToCount, number)
    val result = numberToCount.lastKey() - numberToCount.firstKey()
    increase(numberToCount, number)
    return result
}

fun increase(numberToCount: TreeMap<Int, Int>, number: Int) {
    numberToCount[number] = numberToCount.getOrDefault(number, 0) + 1
}

fun decrease(numberToCount: TreeMap<Int, Int>, number: Int) {
    val count = numberToCount.getValue(number) - 1
    if (count == 0) {
        numberToCount.remove(number)
    } else {
        numberToCount[number] = count
    }
}