class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        
        // Case 1: Only one subarray of size n exists
        if (k == n) {
            int max = 0;
            for (int num : nums) {
                max = Math.max(max, num);
            }
            return max;
        }
        
        // Count global frequencies (0 <= nums[i] <= 50)
        int[] count = new int[51];
        for (int num : nums) {
            count[num]++;
        }
        
        // Case 2: Every element is its own window
        if (k == 1) {
            for (int i = 50; i >= 0; i--) {
                if (count[i] == 1) {
                    return i;
                }
            }
            return -1;
        }
        
        // Case 3: Only the first and last elements can belong to a single window
        int ans = -1;
        if (count[nums[0]] == 1) {
            ans = Math.max(ans, nums[0]);
        }
        if (count[nums[n - 1]] == 1) {
            ans = Math.max(ans, nums[n - 1]);
        }
        
        return ans;
    }
}
