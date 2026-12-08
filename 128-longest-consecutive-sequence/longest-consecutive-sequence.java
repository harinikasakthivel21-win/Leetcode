class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int count = 0;
        int max = 0;
        for (int num : set) {
            count = 1;
            if (!set.contains(num - 1)) {
                count = 1;
                while (set.contains(num + count)) {
                    count++;
                     }
                     max = Math.max(count, max);
            }
        }
        return max;
    }
}