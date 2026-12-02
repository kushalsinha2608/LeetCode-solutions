class Solution {
    public int digitFrequencyScore(int n) {
    int[] nums=new int[10];
    for(int i=n;i>0;i/=10)
    {
        int d=i%10;
        nums[d]++;
    }    
    int s=0;
    for(int i=0;i<10;i++)
    {
        s+=i*nums[i];
    }
    return s;
    }
}