// https://codeforces.com/blog/entry/156984

import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a));
      }
    }
  }

  static int solve(int[] a) {
    int[] invariants =
        IntStream.range(0, a.length).map(i -> a[i] - i).distinct().sorted().toArray();

    int result = 0;
    int count = 0;
    for (int i = 0; i < invariants.length; ++i) {
      if (i != 0 && invariants[i] == invariants[i - 1] + 1) {
        ++count;
      } else {
        count = 1;
      }

      result = Math.max(result, count);
    }

    return result;
  }
}