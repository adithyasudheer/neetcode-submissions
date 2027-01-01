class Solution {
    int choose(int[] nums, int idx,int []dp)
    {
        if(idx>=nums.length)
            return 0;
        if(dp[idx]!=-1)
            return dp[idx];
        int take=0,notake=0;
        take=nums[idx]+choose(nums,idx+2,dp);
        notake=choose(nums,idx+1,dp);
        return dp[idx]=Math.max(take,notake);
    }
    public int rob(int[] nums) 
    {
        if(nums.length==1)
            return nums[0];
        int []dp=new int[nums.length];
        Arrays.fill(dp,-1);
        int []nums2=new int[nums.length-1];
        int []nums3=new int[nums.length-1];
        for(int i=0;i<nums.length-1;i++)
            nums2[i]=nums[i];
        for(int i=0;i<nums.length-1;i++)
            nums3[i]=nums[i+1];
        int one=choose(nums2,0,dp);
        Arrays.fill(dp,-1);
        int two=choose(nums3,0,dp);
        return Math.max(one,two);
    }
}
