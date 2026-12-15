import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int m = sc.nextInt();

        System.out.println(solve(n, m));
      }
    }
  }

  static String solve(int n, int m) {
    int[][] result = new int[n][m];
    for (int r = 0; r < n; ++r) {
      for (int c = 0; c < m; ++c) {
        int restR = r;
        int restC = c;
        int factor = 1;
        while (restR != 0 || restC != 0) {
          int remainderR = restR % 2;
          int remainderC = restC % 2;

          int term;
          if (remainderR == 0 && remainderC == 0) {
            term = 0;
          } else if (remainderR == 0 && remainderC == 1) {
            term = 1;
          } else if (remainderR == 1 && remainderC == 0) {
            term = 2;
          } else {
            term = 3;
          }

          result[r][c] += term * factor;

          restR /= 2;
          restC /= 2;
          factor *= 4;
        }
      }
    }

    return "%d\n%s"
        .formatted(
            n * m,
            Arrays.stream(result)
                .map(line ->
                    Arrays.stream(line).mapToObj(String::valueOf).collect(Collectors.joining(" ")))
                .collect(Collectors.joining("\n")));
  }
}