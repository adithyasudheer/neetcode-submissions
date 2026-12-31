class Solution {
    public boolean isValid(String s) 
    {
        Stack<Character>st=new Stack<>();
        char[]ch=s.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]=='('||ch[i]=='{'||ch[i]=='[')
                st.push(ch[i]);
            else
            {
                if(st.isEmpty())
                    return false;
                char b=ch[i];
                char e=st.peek();
                if((e=='('&&b==')') || (e=='['&&b==']') || (e=='{'&&b=='}'))
                    st.pop();
                else
                    return false;
            }
        }    
        if(!st.isEmpty())
            return false;
        return true;
    }
}
