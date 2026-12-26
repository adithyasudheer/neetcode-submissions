class DSU{
    int []parent;
    DSU(int n)
    {
        parent= new int[n];
        for(int i=0;i<n;i++)
            parent[i]=i;
    }
    int findp(int u)
    {
        if(parent[u]==u)
            return u;
        return parent[u]=findp(parent[u]);
    }
    void union(int u, int v)
    {
        int paru=findp(u);
        int parv=findp(v);
        if(paru!=parv)
            parent[Math.max(paru,parv)]=Math.min(paru,parv);
    }
}
class Solution {
    public int[] findRedundantConnection(int[][] edges) 
    {
        DSU dsu=new DSU(edges.length+1);
        for(int i=0;i<edges.length;i++)
        {
            int fu=dsu.findp(edges[i][0]);
            int fv=dsu.findp(edges[i][1]);
            if(fu==fv)
                return new int[]{edges[i][0],edges[i][1]};
            dsu.union(edges[i][0],edges[i][1]);
        }    
        return new int[2];
    }
}
