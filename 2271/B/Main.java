import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a, k) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(int[] a, int k) {
    Map<Integer, Integer> valueToCount = new HashMap<>();
    for (int ai : a) {
      valueToCount.put(ai, valueToCount.getOrDefault(ai, 0) + 1);
    }

    for (int value = 0; ; ++value) {
      int count = valueToCount.getOrDefault(value, 0);
      if (count <= 2 * (k - 1)) {
        return false;
      }
      if (count == 2 * k - 1) {
        return true;
      }
    }
  }
}