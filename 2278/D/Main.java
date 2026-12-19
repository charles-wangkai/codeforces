import java.util.HashMap;
import java.util.Map;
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

  static String solve(int[] a) {
    Map<Integer, Integer> valueToCount = new HashMap<>();
    for (int ai : a) {
      valueToCount.put(ai, valueToCount.getOrDefault(ai, 0) + 1);
    }

    int[] sortedValues =
        valueToCount.keySet().stream().mapToInt(Integer::intValue).sorted().toArray();

    long cost = 0;
    int countSum = 0;
    int prevValue = Integer.MIN_VALUE;
    for (int value : sortedValues) {
      cost += (long) Math.min(countSum, a.length - countSum) * (value - prevValue);

      countSum += valueToCount.get(value);
      prevValue = value;
    }

    return "%d %d".formatted(cost, sortedValues[sortedValues.length - 1] - sortedValues[0]);
  }
}