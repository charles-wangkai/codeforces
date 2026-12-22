import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  static final String TARGET = "hard";

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int n = sc.nextInt();
      String s = sc.next();
      int[] a = new int[n];
      for (int i = 0; i < a.length; ++i) {
        a[i] = sc.nextInt();
      }

      System.out.println(solve(s, a));
    }
  }

  static long solve(String s, int[] a) {
    long[] dp = new long[TARGET.length() + 1];
    Arrays.fill(dp, Long.MIN_VALUE);
    dp[0] = 0;

    for (int i = 0; i < s.length(); ++i) {
      for (int prev = TARGET.length() - 1; prev >= 0; --prev) {
        if (dp[prev] != Long.MIN_VALUE) {
          int curr = prev + ((s.charAt(i) == TARGET.charAt(prev)) ? 1 : 0);
          dp[curr] = Math.max(dp[curr], dp[prev] + a[i]);
        }
      }
    }

    return Arrays.stream(a).asLongStream().sum()
        - IntStream.range(0, TARGET.length()).mapToLong(i -> dp[i]).max().getAsLong();
  }
}