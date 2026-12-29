import java.util.Arrays;

class Solution {
    public int majorityElement(int[] nums) {
        int maxfreq = 0 , ans = 0 ;
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums ){
            int freq = map.getOrDefault(num,0) + 1;
            map.put(num , freq);
            if(freq > maxfreq){
                maxfreq = freq ;
                ans = num ;
            }
            if(maxfreq > nums.length / 2){
                return ans;
            }
        }
        return 0;
    }
}