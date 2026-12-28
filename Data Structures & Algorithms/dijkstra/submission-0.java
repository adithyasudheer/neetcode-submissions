class Solution {
    int dijkstra(int n, List<List<int[]>> g, int src, int tar)
    {
        int []dis=new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[src]=0;
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        int []t=new int[2];
        t[0]=0;
        t[1]=src;
        pq.offer(t);
        while(!pq.isEmpty())
        {
            int []x=new int[2];
            x=pq.poll();
            int distance=x[0],node=x[1];
            if(node==tar)
                return distance;
            if(distance==dis[node])
            {
                for(int i=0;i<g.get(node).size();i++)
                {
                    int neignode=g.get(node).get(i)[0];
                    int neigdis=g.get(node).get(i)[1];
                    if(distance+neigdis<dis[neignode])
                    {
                        dis[neignode]=distance+neigdis;
                        int []tem=new int[2];
                        tem[0]=distance+neigdis;
                        tem[1]=neignode;
                        pq.offer(tem);
                    }
                }
            }
        }
        if(dis[tar]==Integer.MAX_VALUE)
            return -1;
        return dis[tar];
    }
    public Map<Integer, Integer> shortestPath(int n, List<List<Integer>> edges, int src) 
    {
        List<List<int[]>>g=new ArrayList<>();
        for(int i=0;i<n;i++)
            g.add(new ArrayList<>());
        for(int i=0;i<edges.size();i++)
        {
            int []t=new int[2];
            t[0]=edges.get(i).get(1);
            t[1]=edges.get(i).get(2);
            g.get(edges.get(i).get(0)).add(t);
        }
        Map<Integer,Integer>res=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int dis=dijkstra(n,g,src,i);
            res.put(i,dis);
        }
        return res;
    }  
}
