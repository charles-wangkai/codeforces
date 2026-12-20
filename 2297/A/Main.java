import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int x = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a, x));
      }
    }
  }

  static String solve(int[] a, int x) {
    int[] preCosts = buildPreCosts(a, x);
    int[] postCosts = buildPostCosts(a, x);

    return IntStream.range(0, preCosts.length)
        .map(i -> Math.max(preCosts[i], postCosts[i]))
        .mapToObj(String::valueOf)
        .collect(Collectors.joining(" "));
  }

  static int[] buildPreCosts(int[] a, int x) {
    int[] result = new int[a.length];
    int max = x;
    int cost = x;
    for (int i = 0; i < result.length; ++i) {
      max = Math.max(max, a[i]);
      cost += max;
      result[i] = cost;
    }

    return result;
  }

  static int[] buildPostCosts(int[] a, int x) {
    int[] result = new int[a.length];
    int max = Integer.MIN_VALUE;
    int cost = 0;
    for (int i = 0; i < result.length; ++i) {
      max = Math.max(max, a[i]);
      cost += max;
      result[i] = cost + Math.max(max, x);
    }

    return result;
  }
}