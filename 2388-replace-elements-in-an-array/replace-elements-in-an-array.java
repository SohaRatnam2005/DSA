
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Apply operations
        for (int i = 0; i < operations.length; i++) {

            int oldNum = operations[i][0];
            int newNum = operations[i][1];

            // Find the index of oldNum
            int index = map.get(oldNum);

            // Replace the number
            nums[index] = newNum;

            // Update the map
            map.remove(oldNum);
            map.put(newNum, index);
        }

        return nums;
    }
}
