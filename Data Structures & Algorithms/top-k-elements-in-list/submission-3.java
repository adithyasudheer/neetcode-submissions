class Solution {
    public int[] topKFrequent(int[] nums, int k) 
    {
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->b[0]-a[0]);
        Map<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(m.containsKey(nums[i]))
                m.put(nums[i],m.getOrDefault(nums[i],0)+1);
            else
                m.put(nums[i],1);
        }
        for(Map.Entry<Integer,Integer>itr:m.entrySet())
        {
            pq.add(new int[]{itr.getValue(),itr.getKey()});
        }
        int []res=new int[k];
        for(int i=0;i<k;i++)
            res[i]=pq.poll()[1];
        return res;
    }
}
