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

        System.out.println(solve(a) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(int[] a) {
    for (int i = 1; i < a.length; ++i) {
      int diff = a[i] - a[i - 1];
      if (diff > 0) {
        for (int j = i; j < a.length; ++j) {
          a[j] -= diff;
          if (a[j] < 0) {
            return false;
          }
        }
      }
    }

    return true;
  }
}