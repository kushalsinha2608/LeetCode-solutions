class Solution {
    public boolean isPrefixString(String s, String[] words) {
    int n=words.length;
    int i;
    int l=0;
    for(i=0;i<n;i++)
    {
        int r=words[i].length();
        if(l+r>s.length())
        {
            return false;
        }
        if(!s.substring(l,l+r).equals(words[i]))
        {
            return false;
        }
        l=l+r;
        if(l==s.length())
        {
            return true;
        }
    }    
    return false;
    }
}