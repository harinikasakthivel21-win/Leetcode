class Solution {
    public int firstMissingPositive(int[] nums) {
        int max=nums[0];
        HashSet<Integer> set= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
            max=Math.max(max, nums[i]);
        }
        for(int i=1;i<=nums.length;i++){
            if(!set.contains(i) && i!=0){
                return i;
            }
        }
        return max+1;
    }
}