import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int p = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a, k, p));
      }
    }
  }

  static long solve(int[] a, int k, int p) {
    Arrays.sort(a);

    long result = Arrays.stream(a).asLongStream().sum();
    long rest = result;
    for (int i = 0; i < a.length; ++i) {
      rest -= a[i];

      if ((i + 1) % k == 0) {
        result = Math.max(result, (i + 1L) / k * p + rest);
      }
    }

    return result;
  }
}