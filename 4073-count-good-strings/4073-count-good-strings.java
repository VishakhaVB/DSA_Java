class Solution {

    static final long MOD = 1000000007;

    public int countGoodStrings(long n) {
        return (int)((2 * fibonacci(n)) % MOD);
    }

    private long fibonacci(long n) {

        if (n == 0) {
            return 0;
        }

        long[] result = fibonacciPair(n);

        return result[0];
    }

    // Returns {F(n), F(n+1)}
    private long[] fibonacciPair(long n) {

        if (n == 0) {
            return new long[]{0, 1};
        }

        long[] pair = fibonacciPair(n / 2);

        long a = pair[0]; // F(k)
        long b = pair[1]; // F(k+1)

        long c = (a * ((2 * b % MOD - a + MOD) % MOD)) % MOD;
        long d = (a * a % MOD + b * b % MOD) % MOD;

        if (n % 2 == 0) {
            return new long[]{c, d};
        } else {
            return new long[]{d, (c + d) % MOD};
        }
    }
}