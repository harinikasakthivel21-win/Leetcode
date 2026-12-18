class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int dp[]=new int [n];
        if(n==1)
        dp[0]=nums[0];
        else{
        dp[0]=nums[0];
        int max= Math.max(nums[0],nums[1]);
        dp[1]=max;
        for(int i=2;i<n;i++){
            dp[i]=Math.max(dp[i-1], nums[i]+dp[i-2]);
        }
        }
        return dp[n-1];
    }
}