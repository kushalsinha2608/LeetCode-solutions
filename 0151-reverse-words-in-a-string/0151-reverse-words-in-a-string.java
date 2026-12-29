class Solution {
    public String reverseWords(String s) {
    String[] arr=s.trim().split("\\s+");
    String ans="";
    int n=arr.length;int i;
    for(i=n-1;i>=0;i--)
    {
        ans+=arr[i];
        if(i!=0)
        {
            ans+=" ";
        }
    }    
    return ans;
    }
}