import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        sc.nextInt();
        int k = sc.nextInt();
        String s = sc.next();

        System.out.println(solve(s, k));
      }
    }
  }

  static int solve(String s, int k) {
    int[] wRightIndices = buildRightIndices(s, 'w');
    int[] lRightIndices = buildRightIndices(s, 'l');

    int result = 0;
    int oCount = 0;
    int nonOCount = 0;
    for (int i = 0; i < s.length(); ++i) {
      int rightNeeded = computeRightNeeded(wRightIndices, lRightIndices, i);
      if (rightNeeded <= k) {
        int oLength = oCount + Math.min(nonOCount, k - rightNeeded);
        if (oLength != 0) {
          result = Math.max(result, oLength + 2);
        }
      }

      if (s.charAt(i) == 'o') {
        ++oCount;
      } else {
        ++nonOCount;
      }
    }

    return result;
  }

  static int computeRightNeeded(int[] wRightIndices, int[] lRightIndices, int index) {
    int n = wRightIndices.length - 1;

    if (wRightIndices[index] != -1) {
      if (lRightIndices[wRightIndices[index]] != -1) {
        return 0;
      }
      if (wRightIndices[index] != n - 1) {
        return 1;
      }
    }

    if (lRightIndices[index + 1] != -1) {
      return 1;
    }

    return (index == n - 1) ? Integer.MAX_VALUE : 2;
  }

  static int[] buildRightIndices(String s, char target) {
    int[] result = new int[s.length() + 1];
    result[result.length - 1] = -1;

    for (int i = result.length - 2; i >= 0; --i) {
      result[i] = (s.charAt(i) == target) ? i : (result[i + 1]);
    }

    return result;
  }
}