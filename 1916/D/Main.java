import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();

        System.out.println(solve(n));
      }
    }
  }

  static String solve(int n) {
    return String.join("\n", search(n));
  }

  static String[] search(int n) {
    if (n == 1) {
      return new String[] {"1"};
    }
    if (n == 3) {
      return new String[] {"169", "196", "961"};
    }

    String zeros = "0".repeat((n - 3) / 2);

    return Stream.concat(
            Arrays.stream(search(n - 2)).map(s -> "%s00".formatted(s)),
            Stream.of("1%s6%s9".formatted(zeros, zeros), "9%s6%s1".formatted(zeros, zeros)))
        .toArray(String[]::new);
  }
}