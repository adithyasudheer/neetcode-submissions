class Solution {
    void calc(int[] nums,List<List<Integer>>res,List<Integer>temp,int l)
    {

        res.add(new ArrayList<>(temp));

        for(int i=l;i<nums.length;i++)
        {
            if(i>l && nums[i]==nums[i-1])
                continue;
            temp.add(nums[i]);
            calc(nums,res,temp,i+1);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        List<List<Integer>>res=new ArrayList<>();
        Arrays.sort(nums);
        calc(nums,res,new ArrayList<>(),0);
        return res;    
    }
}
