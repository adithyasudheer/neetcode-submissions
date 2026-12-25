class Solution {
public:
    int characterReplacement(string s, int k) 
    {
        vector<int>count(26,0);
        int res=0,l=0,maxf=0;
        for(int i=0;i<s.length();i++)
        {
            count[s[i]-'A']++;
            maxf=max(maxf,count[s[i]-'A']);
            while(i-l+1-maxf>k)
            {
                count[s[l]-'A']--;
                l++;
            }
            res=max(res,i-l+1);
        }
        return res;
    }
};
