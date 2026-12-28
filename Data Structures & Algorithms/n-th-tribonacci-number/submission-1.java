class Solution {
    int helper(int idx,int []dp)
    {
        if(idx<0)
            return 0;
        if(idx==0)
            return 0;
        if(idx==1)
            return 1;
        if(idx==2)
            return 1;
        if(dp[idx]!=-1)
            return dp[idx];
        return dp[idx]=helper(idx-1,dp)+helper(idx-2,dp)+helper(idx-3,dp);
    }
    public int tribonacci(int n) {
        int []dp=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(n,dp);
    }
}