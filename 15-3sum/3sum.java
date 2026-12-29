class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0 ; i < nums.length - 2 ; i++){
            if(nums[i] > 0) break ; // if nums[i] is graeter then 0 then adding any greater number will give positive number
            if(i > 0 && nums[i] == nums[i - 1]) continue ; // to avoid duplicates
            int left = i+1 , right = nums.length - 1 ;
            while(left < right){
                int total = nums[i] + nums[left] + nums[right];
                if(total < 0 ){
                    left++;
                }
                else if( total > 0 ){
                    right--;
                }
                else{
                   res.add( Arrays.asList(nums[i] , nums[left] , nums[right]));
                   left++;
                   right--;

                   while(left < right && nums[left] == nums[left - 1]) left++;// to avoid duplicates on left
                   while(left < right && nums[right] == nums[right + 1]) right--;// to avoid duplicates on right
                }
            }
        }
        return res ;
    }
}