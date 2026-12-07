class Solution {
    public int minimumBuckets(String hamsters) {
    char[] arr=hamsters.toCharArray();
    int n=arr.length;
    int i,c=0;
    for(i=0;i<n;i++)
    {
        if(arr[i]=='H')
        {
            if(i>0&&arr[i-1]=='B')
            {
                continue;
            }
            if(i+1<n && arr[i+1]=='.')
            {
                arr[i+1]='B';
                c++;
            }
            else if(i>0 && arr[i-1]=='.')
            {
                arr[i-1]='B';
                c++;
            }
            else
            {
                return -1;
            }
        }
    }
    return c;
    }
}