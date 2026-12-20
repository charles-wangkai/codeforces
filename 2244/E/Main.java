import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        sc.nextInt();
        int q = sc.nextInt();
        String s = sc.next();
        int[] l = new int[q];
        int[] r = new int[q];
        int[] k = new int[q];
        for (int i = 0; i < q; ++i) {
          l[i] = sc.nextInt();
          r[i] = sc.nextInt();
          k[i] = sc.nextInt();
        }

        System.out.println(solve(s, l, r, k));
      }
    }
  }

  static String solve(String s, int[] l, int[] r, int[] k) {
    int[] prefixCounts = new int[s.length()];
    for (int i = 1; i < prefixCounts.length; ++i) {
      prefixCounts[i] = prefixCounts[i - 1] + ((s.charAt(i) == s.charAt(i - 1)) ? 1 : 0);
    }

    return IntStream.range(0, l.length)
        .mapToObj(
            i -> ((prefixCounts[r[i] - 1] - prefixCounts[l[i] - 1] + 1) / 2 <= k[i]) ? "YES" : "NO")
        .collect(Collectors.joining("\n"));
  }
}