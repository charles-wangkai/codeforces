import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  static final ModInt MOD_INT = new ModInt(998_244_353);

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int t = sc.nextInt();
      for (int tc = 0; tc < t; ++tc) {
        int n = sc.nextInt();
        int[] a = new int[n + 1];
        for (int i = 0; i < a.length; ++i) {
          a[i] = sc.nextInt();
        }

        System.out.println(solve(a));
      }
    }
  }

  static int solve(int[] a) {
    int n = a.length - 1;

    int[] selves = IntStream.range(1, a.length).map(i -> a[i]).toArray();
    int maxValue = Arrays.stream(selves).max().getAsInt();
    if (maxValue == 0) {
      return PMod(n, n);
    }

    int countForMax = (int) Arrays.stream(selves).filter(x -> x == maxValue).count();

    int maxIndex = Math.min(n - 1, Arrays.stream(a).sum() - 1 - (maxValue - 1) * n);

    return IntStream.rangeClosed(countForMax - 1, maxIndex)
        .map(index ->
            MOD_INT.multiplyMod(
                MOD_INT.multiplyMod(countForMax, PMod(index, countForMax - 1)),
                PMod(n - countForMax, n - countForMax)))
        .reduce(0, MOD_INT::addMod);
  }

  static int PMod(int n, int r) {
    return IntStream.range(0, r).map(i -> n - i).reduce(1, MOD_INT::multiplyMod);
  }
}

class ModInt {
  int modulus;

  ModInt(int modulus) {
    this.modulus = modulus;
  }

  int mod(long x) {
    return Math.floorMod(x, modulus);
  }

  int modInv(int x) {
    return BigInteger.valueOf(x).modInverse(BigInteger.valueOf(modulus)).intValue();
  }

  int addMod(int x, int y) {
    return mod(x + y);
  }

  int multiplyMod(int x, int y) {
    return mod((long) x * y);
  }

  int divideMod(int x, int y) {
    return multiplyMod(x, modInv(y));
  }

  int powMod(int base, long exponent) {
    if (exponent == 0) {
      return 1;
    }

    return multiplyMod(
        (exponent % 2 == 0) ? 1 : base, powMod(multiplyMod(base, base), exponent / 2));
  }
}
