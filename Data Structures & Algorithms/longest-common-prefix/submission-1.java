class TrieNode{
    TrieNode[]next=new TrieNode[26];
    public void insert(TrieNode root, String s)
    {
        for(int i=0;i<s.length();i++)
        {
            if(root.next[s.charAt(i)-'a']==null)
            {
                root.next[s.charAt(i)-'a']=new TrieNode();
            }
            root=root.next[s.charAt(i)-'a'];
        }
    }
    public int lcp(TrieNode root, int len, String s)
    {
        for(int i=0;i<len;i++)
        {
            if(root.next[s.charAt(i)-'a']==null)
                return i;
            root=root.next[s.charAt(i)-'a'];
        }
        return len;
    }
}
class Solution {
    public String longestCommonPrefix(String[] strs) 
    {
        int prefixLen=strs[0].length(),mini=0;
        for(int i=1;i<strs.length;i++)
        {
            if(prefixLen>strs[i].length())
            {
                prefixLen=strs[i].length();
                mini=i;
            }
        }
        TrieNode root=new TrieNode();
        root.insert(root,strs[mini]);
        for(int i=0;i<strs.length;i++)
        {
            prefixLen=root.lcp(root,prefixLen,strs[i]);
        }
        return strs[mini].substring(0,prefixLen);
    }
}