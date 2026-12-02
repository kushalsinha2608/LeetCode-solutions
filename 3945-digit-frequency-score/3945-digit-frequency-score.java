class Solution {
    public int digitFrequencyScore(int n) {
    int s=0;
    for(int i=n;i>0;i/=10)
    {
        int d=i%10;
        s+=d;
    }    
    return s;
    }
}