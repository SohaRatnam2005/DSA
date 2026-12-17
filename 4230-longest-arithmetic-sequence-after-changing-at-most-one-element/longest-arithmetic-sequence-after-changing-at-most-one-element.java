
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Longest arithmetic subarray ending at i
        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        int max_len = 2;

        for (int i = 0; i < n; i++) {
            max_len = Math.max(max_len, left[i]);
            max_len = Math.max(max_len, right[i]);
        }

        // Replace first or last element
        max_len = Math.max(max_len, left[n - 2] + 1);
        max_len = Math.max(max_len, right[1] + 1);

        // Replace a middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend from either side
            max_len = Math.max(max_len, left[i - 1] + 1);
            max_len = Math.max(max_len, right[i + 1] + 1);

            long sum = (long) nums[i - 1] + nums[i + 1];

            // Check whether an integer midpoint exists
            if (sum % 2 == 0) {

                long diff = sum / 2 - nums[i - 1];

                int l = 1;
                int r = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {
                    l = left[i - 1];
                }

                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == diff) {
                    r = right[i + 1];
                }

                max_len = Math.max(max_len, l + r + 1);
            }
        }

        return max_len;
    }
}
