class Solution {
    void dfs(List<List<Integer>>g, int u, int n, boolean []vis)
    {
        if(u>n)
            return;
        vis[u]=true;
        for(int i=0;i<g.get(u).size();i++)
        {
            if(vis[g.get(u).get(i)]==false)
                dfs(g,g.get(u).get(i),n,vis);
        }        
    }
    public int countComponents(int n, int[][] edges) 
    {
        List<List<Integer>>g=new ArrayList<>();
        for(int i=0;i<n;i++)
            g.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++)
        {
            g.get(edges[i][0]).add(edges[i][1]);
            g.get(edges[i][1]).add(edges[i][0]);            
        }
        boolean []vis=new boolean[n];
        for(int i=0;i<n;i++)
            vis[i]=false;
        int comp=0;
        for(int i=0;i<n;i++)
        {
            if(vis[i]==false)
            {
                dfs(g,i,n,vis);
                comp++;
            }
        }
        return comp;
    }
}
