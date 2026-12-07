import java.util.Arrays;
import java.util.Scanner;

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

  static long solve(int[] a) {
    Arrays.sort(a);

    int total = Arrays.stream(a).map(ai -> 1 << ai).sum();

    int rest = total / 2;
    int sum = 0;
    for (int i = a.length - 1; i >= 0; --i) {
      int step = 1 << a[i];
      if (step <= rest) {
        rest -= step;
        sum += step;
      }
    }

    return (long) sum * (total - sum);
  }
}