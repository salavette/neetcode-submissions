class Solution {
    public boolean hasDuplicate(int[] nums) {
        // 1 2 1 1 2
        
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }

        }
        return false;
    }
}