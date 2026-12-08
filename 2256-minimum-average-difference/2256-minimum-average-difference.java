class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long pref = 0, suff = 0;
        for (int x : nums) suff += x;

        int res = 0;
        long best = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            pref += nums[i];
            suff -= nums[i];
            long left = pref / (i + 1);
            long right = (i == n - 1) ? 0 : suff / (n - 1 - i);
            long diff = Math.abs(left - right);
            if (diff < best) {
                best = diff;
                res = i;
            }
        }
        return res;
    }
}