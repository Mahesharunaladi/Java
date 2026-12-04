class Solution {
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = (long)a / gcd(a, b) * b;
        long ac = (long)a / gcd(a, c) * c;
        long bc = (long)b / gcd(b, c) * c;
        long abc = ab / gcd(ab, c) * c;

        long left = 1, right = 2000000000;

        while (left < right) {
            long middle = left + (right - left) / 2;

            long count = middle / a + middle / b + middle / c
                       - middle / ab - middle / ac - middle / bc
                       + middle / abc;

            if (count >= n) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }

        return (int)left;
    }
}