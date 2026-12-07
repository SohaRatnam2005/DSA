class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int left_product = 1 ;
        for(int i = 0 ; i < nums.length ; i++){
            ans[i] = left_product ; // 1 , 1 , 2 , 6 
            left_product *= nums[i];
        }
        int right_product = 1 ;
        for( int i = nums.length - 1 ; i >= 0 ; i--){
            ans[i] *= right_product ; 
            right_product *= nums[i];
        }
        return ans ;
    }
}
