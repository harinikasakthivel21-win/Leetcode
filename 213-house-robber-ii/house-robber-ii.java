class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n];
        if (n == 1) {
            dp[0] = nums[0];
            return dp[0];
        }

        dp[n-1] = nums[n-1];
        dp[n-2] = Math.max(nums[n-1], nums[n-2]);

        for (int i = n-3; i >0; i--) {
            dp[i] = Math.max(dp[i + 1], nums[i] + dp[i + 2]);
        }
       

       int arr[]=new int[n];
       arr[0]=nums[0];
       arr[1]=Math.max(nums[0],nums[1]);
       for(int i=2;i<n-1;i++){
        arr[i]=Math.max(arr[i-1],nums[i]+arr[i-2]);
       }

       int res= Math.max(dp[1], arr[n-2]);
        return res;
    }
}