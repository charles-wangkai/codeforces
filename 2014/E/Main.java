import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int h = sc.nextInt();
        int[] a = new int[h];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }
        int[] u = new int[m];
        int[] v = new int[m];
        int[] w = new int[m];
        for (int i = 0; i < m; ++i) {
          u[i] = sc.nextInt();
          v[i] = sc.nextInt();
          w[i] = sc.nextInt();
        }

        System.out.println(solve(n, u, v, w, a));
      }
    }
  }

  static long solve(int n, int[] u, int[] v, int[] w, int[] a) {
    @SuppressWarnings("unchecked")
    List<Integer>[] edgeLists = new List[n];
    for (int i = 0; i < edgeLists.length; ++i) {
      edgeLists[i] = new ArrayList<>();
    }
    for (int i = 0; i < u.length; ++i) {
      edgeLists[u[i] - 1].add(i);
      edgeLists[v[i] - 1].add(i);
    }

    Set<Integer> horseNodes =
        Arrays.stream(a).map(ai -> ai - 1).boxed().collect(Collectors.toSet());

    long[] distances1 = computeDistances(u, v, w, edgeLists, horseNodes, 0);
    if (distances1[n - 1] == Long.MAX_VALUE) {
      return -1;
    }

    long[] distances2 = computeDistances(u, v, w, edgeLists, horseNodes, n - 1);

    return IntStream.range(0, n)
        .filter(i -> distances1[i] != Long.MAX_VALUE && distances2[i] != Long.MAX_VALUE)
        .mapToLong(i -> Math.max(distances1[i], distances2[i]))
        .min()
        .getAsLong();
  }

  static long[] computeDistances(
      int[] u,
      int[] v,
      int[] w,
      List<Integer>[] edgeLists,
      Set<Integer> horseNodes,
      int startNode) {
    int n = edgeLists.length;

    long[][] distances = new long[n][2];
    for (int i = 0; i < distances.length; ++i) {
      Arrays.fill(distances[i], Long.MAX_VALUE);
    }

    PriorityQueue<Element> pq = new PriorityQueue<>(Comparator.comparing(Element::distance));
    pq.offer(new Element(startNode, false, 0));

    while (!pq.isEmpty()) {
      Element head = pq.poll();
      if (distances[head.node()][head.withHorse() ? 1 : 0] == Long.MAX_VALUE) {
        distances[head.node()][head.withHorse() ? 1 : 0] = head.distance();

        if (!head.withHorse() && horseNodes.contains(head.node())) {
          pq.offer(new Element(head.node(), true, head.distance()));
        }

        for (int edge : edgeLists[head.node()]) {
          int adj = (head.node() == u[edge] - 1) ? (v[edge] - 1) : (u[edge] - 1);
          pq.offer(
              new Element(
                  adj,
                  head.withHorse(),
                  head.distance() + (head.withHorse() ? (w[edge] / 2) : w[edge])));
        }
      }
    }

    return Arrays.stream(distances).mapToLong(d -> Math.min(d[0], d[1])).toArray();
  }
}

record Element(int node, boolean withHorse, long distance) {}
