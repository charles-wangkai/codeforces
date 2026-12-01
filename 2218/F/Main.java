import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println(solve(x, y));
      }
    }
  }

  static String solve(int x, int y) {
    if (x > y || (y % 2 == 0 && x == 0)) {
      return "NO";
    }

    int chainSize = x * 2 + (x + y) % 2;

    List<String> edges = new ArrayList<>();
    for (int i = 0; i < chainSize - 1; ++i) {
      edges.add("%d %d".formatted(i + 1, i + 2));
    }
    for (int i = 0; i < x + y - chainSize; ++i) {
      edges.add("1 %d".formatted(chainSize + 1 + i));
    }

    return "YES\n%s".formatted(String.join("\n", edges));
  }
}