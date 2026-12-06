class Solution {
    public int[] numberGame(int[] nums) {
        int[] arr = new int[nums.length];
        Arrays.sort(nums);
        int bob = 0 ;
        int alice = 1;
        while(alice < nums.length){
            arr[alice] = nums[bob];
            arr[bob] = nums[alice];
            alice = alice + 2 ;
            bob = bob+2;
        }
        return arr ;
    }
}