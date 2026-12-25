import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int a = sc.nextInt();
        int d = sc.nextInt();
        int l = sc.nextInt();
        int r = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(solve(a, d, l, r, k));
      }
    }
  }

  static int solve(int a, int d, int l, int r, int k) {
    int result = -1;
    int next = a;
    for (int i = 0; i < k; ++i) {
      if (next >= l && next <= r) {
        next = r + 1;
      }

      result = next;

      next += d;
    }

    return result;
  }
}