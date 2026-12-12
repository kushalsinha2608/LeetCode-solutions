class Solution {
    public long maxProduct(int[] nums) {
    Arrays.sort(nums);
    int n=nums.length;
    long a=Math.abs((long)nums[0]*nums[1]);
    long b=Math.abs((long)nums[n-1]*nums[n-2]);
    long c=Math.abs((long)nums[0]*nums[n-1]);
    long ans=Math.max(a,Math.max(b,c));
    return 100000*ans;
    }
}