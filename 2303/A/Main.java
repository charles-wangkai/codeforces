import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        String s = sc.next();

        System.out.println(solve(s));
      }
    }
  }

  static long solve(String s) {
    if (s.charAt(s.length() - 1) == 'L') {
      return -1;
    }

    long result = 3;
    for (int i = s.length() - 2; i >= 0; --i) {
      if (s.charAt(i) == 'S') {
        result = result * 2 + 1;
      } else {
        ++result;
      }
    }

    return result;
  }
}