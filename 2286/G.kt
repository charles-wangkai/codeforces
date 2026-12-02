import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.ArrayDeque
import java.util.LinkedHashSet
import java.util.StringTokenizer

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    var st = StringTokenizer(br.readLine())
    val t = st.nextToken().toInt()

    repeat(t) {
        st = StringTokenizer(br.readLine())
        val n = st.nextToken().toInt()
        val m = st.nextToken().toInt()
        val v = IntArray(m)
        val u = IntArray(m)

        repeat(m) { i ->
            st = StringTokenizer(br.readLine())
            v[i] = st.nextToken().toInt()
            u[i] = st.nextToken().toInt()
        }

        println(solve(n, v, u))
    }
}

fun solve(n: Int, v: IntArray, u: IntArray): String {
    val adjSets = Array(n) { LinkedHashSet<Int>() }

    for (i in v.indices) {
        val a = v[i] - 1
        val b = u[i] - 1
        adjSets[a].add(b)
        adjSets[b].add(a)
    }

    val oneDegreeNodes = ArrayDeque<Int>()
    for (i in adjSets.indices) {
        if (adjSets[i].size == 1) {
            oneDegreeNodes.offer(i)
        }
    }

    val chosen = mutableListOf<Int>()
    val removed = BooleanArray(n)
    var index = 0

    while (true) {
        while (index != removed.size && removed[index]) {
            index++
        }
        if (index == removed.size) break

        while (oneDegreeNodes.isNotEmpty() &&
            (removed[oneDegreeNodes.peek()] ||
                adjSets[oneDegreeNodes.peek()].size != 1)
        ) {
            oneDegreeNodes.poll()
        }

        if (oneDegreeNodes.isEmpty()) {
            chosen += index
            remove(adjSets, oneDegreeNodes, removed, index)

            val adj = adjSets[index].first()
            remove(adjSets, oneDegreeNodes, removed, adj)
        } else {
            val node = adjSets[oneDegreeNodes.poll()].first()
            chosen += node
            remove(adjSets, oneDegreeNodes, removed, node)
        }
    }

    return "${chosen.size}\n${chosen.joinToString(" ") { (it + 1).toString() }}"
}

fun remove(
    adjSets: Array<LinkedHashSet<Int>>,
    oneDegreeNodes: ArrayDeque<Int>,
    removed: BooleanArray,
    node: Int
) {
    for (adj in adjSets[node].toList()) {
        adjSets[adj].remove(node)

        if (adjSets[adj].isEmpty()) {
            removed[adj] = true
        } else if (adjSets[adj].size == 1) {
            oneDegreeNodes.offer(adj)
        }
    }

    removed[node] = true
}