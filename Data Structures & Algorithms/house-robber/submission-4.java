class Solution {
    int helper(int []nums, int idx, int []dp)
    {
        if(idx>=nums.length||idx<0)
            return 0;
        if(idx==0)
            return nums[idx];
        if(dp[idx]!=-1)
            return dp[idx];
        int take=0,notake=0;
        take=nums[idx]+helper(nums,idx-2,dp);
        notake=helper(nums,idx-1,dp);
        return dp[idx]=Math.max(take,notake);
    }
    public int rob(int[] nums) 
    {
        int []dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return helper(nums,nums.length-1,dp);    
    }
}
