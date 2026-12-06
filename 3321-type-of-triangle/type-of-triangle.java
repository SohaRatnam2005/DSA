class Solution {
    public String triangleType(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        if(canform(nums[0],nums[1],nums[2])){
            if(set.size() == 1){
                return "equilateral";
            }
            else if (set.size() == 2){
               return "isosceles"; 
            }
            else{
                return "scalene";
            }
        }
        return "none";
    }
    private boolean canform(int a , int b , int c){
        if((a + b > c) && (b+c > a) && (a+c > b)){
            return true ;
        }
        return false ;
    } 
}