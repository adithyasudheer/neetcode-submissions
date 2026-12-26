class Solution {
    public int orangesRotting(int[][] grid)
    {
        Queue<int[]>q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {
                    q.offer(new int[]{i,j});
                }
                if(grid[i][j]==1)
                {
                    fresh++;
                }
            }
        }    
        if(fresh==0)
            return 0;
        int time=0;
        int dirs[][]=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
        while(!q.isEmpty())
        {
            int sz=q.size();
            while(sz>0)
            {
                int []t=q.poll();
                for(int[] cord:dirs)
                {
                    int x=cord[0]+t[1],y=cord[1]+t[0];
                    if(x>=0 && x<grid[0].length && y>=0 && y<grid.length && grid[y][x]==1)
                    {
                        grid[y][x]=2;
                        q.offer(new int[]{y,x});
                    }
                }
                sz--;
            }
            time++;
        }
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==1)
                {
                    return -1;
                }
            }
        }
        return time-1;
    }
}
