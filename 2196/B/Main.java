// https://codeforces.com/blog/entry/151052

import java.util.Scanner;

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
    int n = a.length;

    int root = 1;
    while (root * root < n) {
      ++root;
    }

    int result = 0;
    for (int i = 0; i < a.length; ++i) {
      if (a[i] >= root) {
        for (int aj = 1; i + a[i] * aj < a.length; ++aj) {
          if (a[i + a[i] * aj] == aj) {
            ++result;
          }
        }
        for (int aj = 1; i - a[i] * aj >= 0; ++aj) {
          if (a[i - a[i] * aj] == aj) {
            ++result;
          }
        }
      } else {
        for (int aj = 1; i + a[i] * aj < a.length && aj < root; ++aj) {
          if (a[i + a[i] * aj] == aj) {
            ++result;
          }
        }
      }
    }

    return result;
  }
}