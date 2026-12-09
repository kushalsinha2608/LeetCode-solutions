class Solution {
    public char findTheDifference(String s, String t) {
    int n1=s.length();
    int n2=t.length();
    int s1=0,s2=0;
    for(int i=0;i<n1;i++)
    {
        char ch=s.charAt(i);
        s1+=(int)ch;
    }    
    for(int i=0;i<n2;i++)
    {
        char c=t.charAt(i);
        s2+=(int)c;
    }
    return (char)(s2-s1);
    }
}