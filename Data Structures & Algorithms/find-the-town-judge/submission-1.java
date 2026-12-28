class Solution {
    public int findJudge(int n, int[][] trust) 
    {
        int []outdegree=new int[n];
        int []indegree=new int[n];
        Arrays.fill(outdegree,0);
        for(int i=0;i<trust.length;i++)
        {
            outdegree[trust[i][0]-1]++;
            indegree[trust[i][1]-1]++;
        }    
        for(int i=0;i<n;i++)
        {
            if(outdegree[i]==0 && indegree[i]==n-1)
                return i+1;
        }
        return -1;
    }
}