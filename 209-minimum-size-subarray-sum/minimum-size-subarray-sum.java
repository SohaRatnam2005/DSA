class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        if(sum(nums,0,nums.length - 1) < target) return 0 ;
        int left = 0 ;
        int right = 0;
        int currsum = 0 ;
        int len = Integer.MAX_VALUE; ;
        while(right < nums.length  ) {
           currsum += nums[right];
           while(currsum >= target){
             len = Math.min(len, right - left + 1);
             currsum -= nums[left];
             left++;
           }
           right++;
        }
    return len ;
    }
    public int sum( int[] arr , int left , int right){
        int sum = 0 ;
        for(int i = left ; i <= right ; i++ ){
            sum += arr[i];
        }
        return sum ;
    }
}