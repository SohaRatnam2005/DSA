class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long limit = 100000L;
        // Case 1: +10^5 paired with the two largest elements
        long option1 = limit * nums[n - 1] * nums[n - 2];
        // Case 2: +10^5 paired with the two smallest elements
        long option2 = limit * nums[0] * nums[1];
        // Case 3: -10^5 paired with the smallest and largest elements
        long option3 = -limit * nums[0] * nums[n - 1];
        return Math.max(option1, Math.max(option2, option3)); 
    }
}