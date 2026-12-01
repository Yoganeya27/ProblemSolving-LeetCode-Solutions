
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1, high = 2000000000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid/a + mid/b + mid/c
                       - mid/lcm(a,b)
                       - mid/lcm(b,c)
                       - mid/lcm(a,c)
                       + mid/lcm(lcm(a,b),c);

            if (count < n)
                low = mid + 1;
            else
                high = mid;
        }

        return (int)low;
    }

    long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    long lcm(long a, long b) {
        return a / gcd(a,b) * b;
    }
}
