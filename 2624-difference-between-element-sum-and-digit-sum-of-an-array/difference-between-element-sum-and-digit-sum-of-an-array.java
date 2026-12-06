class Solution {
    public int differenceOfSum(int[] nums) {
        int digit_sum = 0 ,element_sum = 0 ;
        for(int num : nums){
            element_sum += num ;
            if(num > 9 ){
                digit_sum += dg_sum(num);
            }
            else{
                digit_sum += num ;
            }
        }
        int res = Math.abs(digit_sum - element_sum );
        return res ;
        

    }
    private int dg_sum(int num ){
        int sum = 0 ;
        while(num != 0 ){
            int a = num %10 ;
            sum += a ;
            num /= 10 ;
        }
        return sum ;
    }
}