import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        sc.nextInt();
        String[] s = new String[n];
        for (int i = 0; i < s.length; ++i) {
          s[i] = sc.next();
        }

        System.out.println(solve(s) ? "YES" : "NO");
      }
    }
  }

  static boolean solve(String[] s) {
    int[] brickCounts =
        Arrays.stream(s).mapToInt(si -> (int) si.chars().filter(c -> c == '#').count()).toArray();
    int[] sortedIndices =
        IntStream.range(0, brickCounts.length)
            .boxed()
            .sorted(Comparator.comparing(i -> brickCounts[i]))
            .mapToInt(Integer::intValue)
            .toArray();

    return IntStream.range(0, sortedIndices.length - 1)
        .allMatch(i -> check(s[sortedIndices[i]], s[sortedIndices[i + 1]]));
  }

  static boolean check(String up, String down) {
    return IntStream.range(0, up.length())
        .allMatch(i -> up.charAt(i) == '.' || down.charAt(i) == '#');
  }
}