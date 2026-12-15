
class Solution {
    public int pivotIndex(int[] nums) {
        int[] preleft = new int[nums.length];
        int prefixl = 0;
        for(int i = 0; i < nums.length; i++){
            preleft[i] = prefixl + nums[i];
            prefixl = preleft[i];
        }
        for(int i = 0; i < nums.length; i++){
            int left = (i == 0) ? 0 : preleft[i-1];
            int right = preleft[nums.length-1] - preleft[i];
            if(left == right){
                return i;
            }
        }

        return -1;
    }
}
