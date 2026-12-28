/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals)
    {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        Collections.sort(intervals,(a,b)->a.start-b.start);
        int sz=0;
        for(int i=0;i<intervals.size();i++)
        {
            if(pq.isEmpty()||pq.peek()>intervals.get(i).start)
            {
                pq.offer(intervals.get(i).end);
            }
            else
            {
                while(!pq.isEmpty() && pq.peek()<=intervals.get(i).start)
                    pq.poll();
                pq.offer(intervals.get(i).end);
            }

            sz=Math.max(sz,pq.size());
        }
        return sz;
    }
}
