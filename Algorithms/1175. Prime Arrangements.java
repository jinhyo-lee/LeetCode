public class Solution {

    public int numPrimeArrangements(int n) {
        int cnt = countPrimes(n);
        return (int) ((factorial(cnt) * factorial(n - cnt)) % 1_000_000_007);
    }

    private int countPrimes(int n) {
        boolean[] nonPrime = new boolean[n + 1];
        int cnt = 0;
        for (int i = 2; i <= n; i++) {
            if (!nonPrime[i]) {
                cnt++;
                for (int j = i * i; j <= n; j += i) nonPrime[j] = true;
            }
        }

        return cnt;
    }

    private long factorial(int k) {
        long f = 1;
        for (int i = 2; i <= k; i++) f = (f * i) % 1_000_000_007;

        return f;
    }

}
