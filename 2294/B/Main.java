import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int x = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(solve(x, k) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(int x, int k) {
    return x >= k / 2 * 3 + ((k % 2 == 1) ? 1 : 0) && x <= k / 2 * 5 + ((k % 2 == 1) ? 3 : 0);
  }
}