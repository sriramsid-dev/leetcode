class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(nums);
        int[] dp=new int[nums.length];
        int[] dp1=new int[nums.length];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp,1);
        int maxlen=1,bestidx=0;
        for(int i=1;i<nums.length;i++)
        {
            for(int j=0;j<i;j++)
            {
                if (nums[i] % nums[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    dp1[i] = j;
                }
            }
            if (dp[i] > maxlen)
            {
                maxlen = dp[i];
                bestidx = i;
            }
        }
        int curr = bestidx;
        while (curr != -1)
        {
            ans.add(nums[curr]);
            curr = dp1[curr];
        }
        Collections.reverse(ans);
        return ans;
    }
}