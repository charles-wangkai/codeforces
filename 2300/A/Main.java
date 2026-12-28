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
    int result = 0;
    int rCount = 0;
    for (char c : s.toCharArray()) {
      if (c == 'B') {
        ++result;
        rCount = 0;
      } else {
        ++rCount;
        if (rCount == 2) {
          rCount = 0;
          ++result;
        }
      }
    }

    return result;
  }
}