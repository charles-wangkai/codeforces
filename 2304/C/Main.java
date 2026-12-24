import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int s = sc.nextInt();

        System.out.println(solve(n, s));
      }
    }
  }

  static String solve(int n, int s) {
    int needed = n * (n + 1) / 2;
    if (s < needed) {
      return "-1";
    }

    int base = (s - needed) / n;

    int[] result = new int[n];
    int rest = s;
    for (int i = 0; i < result.length; ++i) {
      result[i] = base + i + 1;
      rest -= result[i];
    }
    for (int i = 0; i < rest; ++i) {
      ++result[result.length - 1 - i];
    }

    return Arrays.stream(result).mapToObj(String::valueOf).collect(Collectors.joining(" "));
  }
}