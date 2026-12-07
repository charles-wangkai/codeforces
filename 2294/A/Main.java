import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        sc.nextInt();
        String s = sc.next();

        System.out.println(solve(s));
      }
    }
  }

  static int solve(String s) {
    int index = 0;
    while (index != s.length() - 1 && s.charAt(index) == s.charAt(index + 1)) {
      ++index;
    }

    return index + 1;
  }
}