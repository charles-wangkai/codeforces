import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a));
      }
    }
  }

  static int solve(int[] a) {
    if (IntStream.range(0, a.length - 1).anyMatch(i -> Math.abs(a[i] - a[i + 1]) > 1)) {
      return -1;
    }

    return (int)
        IntStream.range(0, a.length)
            .filter(i -> (i == 0 || a[i] <= a[i - 1]) && (i == a.length - 1 || a[i] <= a[i + 1]))
            .count();
  }
}