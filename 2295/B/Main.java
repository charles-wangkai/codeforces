import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int[] p = new int[n];
        for (int i = 0; i < p.length; ++i) {
          p[i] = sc.nextInt();
        }

        System.out.println(solve(p));
      }
    }
  }

  static long solve(int[] p) {
    int[] sortedIndices =
        IntStream.range(0, p.length)
            .boxed()
            .sorted(Comparator.<Integer, Integer>comparing(i -> p[i]).reversed())
            .mapToInt(Integer::intValue)
            .toArray();

    return IntStream.range(0, sortedIndices.length)
        .map(i -> Math.abs(sortedIndices[i] - ((i == 0) ? 0 : sortedIndices[i - 1])))
        .asLongStream()
        .sum();
  }
}