class Solution {
    public String removeKdigits(String num, int k) {
    int n=num.length();
    Stack<Character> st = new Stack<>();
    if(k==n)
    {
        return "0";
    }    
    for(int i=0;i<n;i++)
    {
        while(!st.isEmpty() && k>0 && (st.peek()>num.charAt(i)))
        {
            st.pop();
            k--;
        }
        st.push(num.charAt(i));
    }
    if(st.isEmpty())
    {
        return "0";
    }
    while(k>0)
    {
        st.pop();
        k--;
    }
    String res="";
    while(!st.isEmpty())
    {
        res=res+st.peek();
        st.pop();
    }
    res=new StringBuilder(res).reverse().toString();
    int len=res.length();
    int i=0;
    while(i<len && res.charAt(i)=='0')
    {
        i++;
    }
    res=res.substring(i);
    if(res.length()==0)
    {
        return "0";
    }
    return res;
    }
}