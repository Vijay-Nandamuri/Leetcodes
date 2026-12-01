class Solution {
    int count = 0;

    public int countMaxOrSubsets(int[] nums) {
        int max = 0;
        for (int x : nums) max |= x;

        dfs(nums, 0, 0, max);
        return count;
    }

    void dfs(int[] nums, int i, int or, int max) {
        if (i == nums.length) {
            if (or == max) count++;
            return;
        }

        dfs(nums, i + 1, or | nums[i], max);
        dfs(nums, i + 1, or, max);
    }
}