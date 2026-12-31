class Solution {
    public int[][] merge(int[][] intervals) 
    {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]>ls=new ArrayList<>();
        ls.add(intervals[0]);
        for(int i=1;i<intervals.length;i++)
        {
            int prev_start=ls.get(ls.size()-1)[0], prev_end=ls.get(ls.size()-1)[1];
            if(intervals[i][0]<=prev_end)
            {
                ls.get(ls.size()-1)[1]=Math.max(prev_end,intervals[i][1]);
            }
            else
            {
                ls.add(intervals[i]);
            }
        }   
        int [][]res=new int[ls.size()][2]; 
        for(int i=0;i<ls.size();i++)
        {
            res[i][0]=ls.get(i)[0];
            res[i][1]=ls.get(i)[1];
        }
        return res;
    }
}
