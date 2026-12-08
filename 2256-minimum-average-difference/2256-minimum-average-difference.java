class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] p = new long[nums.length];
        p[0] = nums[0];
        long min = Long.MAX_VALUE;
        int n = nums.length, ans = 0;
        for (int i = 1; i < nums.length; i++) {
            p[i] = p[i - 1] + nums[i];
        }
        for (int i = 0; i < p.length; i++) {
            long right = (i == n - 1) ? 0 : (p[n - 1] - p[i]) / (n - i - 1);
            long a = Math.abs((p[i] / (i + 1)) - right);
            if (a < min) {
                min = a;
                ans = i;
            }
        }
        return ans;
    }
}