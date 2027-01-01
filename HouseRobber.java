class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        // Compare robbing houses [0 ... n-2] vs [1 ... n-1]
        int maxExcludingLast = robLinear(nums, 0, nums.length - 2);
        int maxExcludingFirst = robLinear(nums, 1, nums.length - 1);

        return Math.max(maxExcludingLast, maxExcludingFirst);
    }

    // Standard House Robber I logic on a linear subarray
    private int robLinear(int[] nums, int start, int end) {
        int prevTwo = 0; // Max money up to house i - 2
        int prevOne = 0; // Max money up to house i - 1

        for (int i = start; i <= end; i++) {
            int current = Math.max(prevOne, prevTwo + nums[i]);
            prevTwo = prevOne;
            prevOne = current;
        }

        return prevOne;
    }
}
