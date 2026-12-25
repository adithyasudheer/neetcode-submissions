class Solution {
    public String minWindow(String s, String t) 
    {
        HashMap<Character,Integer>hm=new HashMap<>();
        HashMap<Character,Integer>window=new HashMap<>();
        for(int i=0;i<t.length();i++)
        {
            hm.put(t.charAt(i),hm.getOrDefault(t.charAt(i),0)+1);
        }   
        int need=hm.size(),have=0; 
        int resl=-1,resr=-1;
        for(int l=0,r=0;r<s.length();r++)
        {
            window.put(s.charAt(r),window.getOrDefault(s.charAt(r),0)+1);
            if(hm.containsKey(s.charAt(r)))
            {
                if(window.get(s.charAt(r)).equals(hm.get(s.charAt(r))))
                {
                    have++;
                    need--;
                }
            }
            while(need==0 && l<=r)
            {
                if(resr==-1 || (r-l+1<resr-resl+1))
                {
                    resl=l;
                    resr=r;
                }
                if(hm.containsKey(s.charAt(l))&& ( hm.get(s.charAt(l)).equals(window.get(s.charAt(l)))))
                {
                    need++;
                    have--;
                }
                window.put(s.charAt(l),window.get(s.charAt(l))-1);
                l++;
            }
        }
        if(resr==-1)
            return "";
        return s.substring(resl,resr+1);
    }
}
