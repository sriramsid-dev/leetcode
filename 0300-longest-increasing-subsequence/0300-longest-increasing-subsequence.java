class Solution {
    //3 10 2 1 20
    public int lengthOfLIS(int[] nums) {
        int[] dp=new int[nums.length];
        int max=0;
        Arrays.fill(dp,1);
      for(int i=1;i<nums.length;i++)
      {
        for(int j=0;j<i;j++)
        {
            if(nums[i]>nums[j])
            {
                dp[i]=Math.max(dp[i],dp[j]+1);
            }
        }
      }
      for(int i=0;i<nums.length;i++)
      {
        max=Math.max(max,dp[i]);
      }
      return max;  
    }
}