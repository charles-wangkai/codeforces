import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println(solve(n, m, x, y));
      }
    }
  }

  static String solve(int n, int m, int x, int y) {
    return (n % 2 == 0 || m % 2 == 0 || x == 1 || x == n || y == 1 || y == m) ? "Alice" : "Bob";
  }
}