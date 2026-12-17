import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }
        int[] b = new int[n];
        for (int i = 0; i < b.length; ++i) {
          b[i] = sc.nextInt();
        }

        System.out.println(solve(a, b, k) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(int[] a, int[] b, int k) {
    return Arrays.stream(a).filter(ai -> ai % 2 == k % 2).count()
        <= Arrays.stream(b).filter(bi -> bi % 2 == k % 2).count();
  }
}