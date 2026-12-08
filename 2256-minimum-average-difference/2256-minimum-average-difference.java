class Solution {
    public int minimumAverageDifference(int[] nums) {
    long min=Long.MAX_VALUE;
    int n=nums.length;
    long left=0;long right;long avg2;
    int ans=0;
    long sum=0;
    for(int i=0;i<n;i++)
    {
        sum+=nums[i];
    }
    for(int i=0;i<n;i++)
    {
        left+=nums[i];
        right = sum-left;
        long avg1=left/(i+1);
        if(i==n-1)
        {
            avg2=0;
        }
        else
        {
            avg2=right/(n-i-1);
        }
        long avg=Math.abs(avg1 - avg2);
        if(avg<min)
        {
            min=avg;
            ans=i;
        }
    }
    return ans;
    }
}