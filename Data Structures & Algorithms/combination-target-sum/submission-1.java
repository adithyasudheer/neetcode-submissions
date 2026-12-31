class Solution {
    void helper(int []nums, int target, List<List<Integer>>res,List<Integer>temp,int idx)
    {
        if(target<0)
            return;
        if(idx>=nums.length)
        {
            if(target==0)
            {
                res.add(new ArrayList<>(temp));
                return;
            }
            return;
        }
        if(target==0)
        {
            res.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        helper(nums,target-nums[idx],res,temp,idx);
        temp.remove(temp.size()-1);
        helper(nums,target,res,temp,idx+1);
    }
    public List<List<Integer>> combinationSum(int[] nums, int target)
    {
        List<List<Integer>>res=new ArrayList<>();
        helper(nums,target,res,new ArrayList<Integer>(),0);
        return res;    
    }
}
