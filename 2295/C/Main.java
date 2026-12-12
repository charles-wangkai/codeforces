import static java.util.Map.entry;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.IntToLongFunction;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int x = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a, x));
      }
    }
  }

  static String solve(int[] a, int x) {
    Map<Character, IntToLongFunction> symbolToOperation =
        Map.ofEntries(
            entry('+', ai -> ai + x), entry('*', ai -> (long) ai * x), entry('-', ai -> ai));

    StringBuilder result = new StringBuilder();
    long prev = Long.MIN_VALUE;
    for (int ai : a) {
      Map<Character, Long> symbolToValue =
          symbolToOperation.keySet().stream()
              .collect(
                  Collectors.toMap(
                      symbol -> symbol, symbol -> symbolToOperation.get(symbol).applyAsLong(ai)));

      long prev_ = prev;
      Optional<Character> symbol =
          symbolToValue.keySet().stream()
              .filter(s -> symbolToValue.get(s) >= prev_)
              .min(Comparator.comparing(symbolToValue::get));
      if (symbol.isEmpty()) {
        return "-1";
      }

      result.append(symbol.get());
      prev = symbolToValue.get(symbol.get());
    }

    return result.toString();
  }
}