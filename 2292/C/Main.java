import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        sc.nextInt();
        String s = sc.next();

        System.out.println(solve(s) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(String s) {
    return s.length() % 2 == 0
        && IntStream.range(0, s.length() - 1).anyMatch(i -> s.charAt(i) == s.charAt(i + 1));
  }
}