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

  static String solve(int[] a) {
    int n = a.length;

    if (IntStream.range(0, n - 1).allMatch(i -> a[i] <= a[i + 1])) {
      return "Bob";
    }

    int[] minPrimeFactors = new int[n];
    int[] maxPrimeFactors = new int[n];
    for (int i = 0; i < n; ++i) {
      minPrimeFactors[i] = 1;
      maxPrimeFactors[i] = 1;

      int rest = a[i];
      for (int j = 2; j * j <= rest; ++j) {
        if (rest % j == 0) {
          if (minPrimeFactors[i] == 1) {
            minPrimeFactors[i] = j;
          }
          maxPrimeFactors[i] = j;

          while (rest % j == 0) {
            rest /= j;
          }
        }
      }
      if (rest != 1) {
        if (minPrimeFactors[i] == 1) {
          minPrimeFactors[i] = rest;
        }
        maxPrimeFactors[i] = rest;
      }
    }

    return (IntStream.range(0, n).anyMatch(i -> minPrimeFactors[i] != maxPrimeFactors[i])
            || IntStream.range(0, n - 1).anyMatch(i -> maxPrimeFactors[i] > minPrimeFactors[i + 1]))
        ? "Alice"
        : "Bob";
  }
}