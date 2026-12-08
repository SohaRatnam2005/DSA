class Solution {
    public int minimumAverageDifference(int[] nums) {
        int[] first = firstAvg(nums);
        int[] last = lastAvg(nums);
        int resultIndex = 0 ;
        int mindiff = Integer.MAX_VALUE ;

        for(int i = 0 ; i < nums.length ; i++){
            int diff = Math.abs(first[i] - last[i]);
            if(diff < mindiff){
                mindiff = diff ;
                resultIndex = i ;
            }
        }
    return resultIndex ;
    }
    private int[] firstAvg(int[] nums) {
    int[] avg = new int[nums.length];
    long sum = 0; 
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            avg[i] = (int) (sum / (i + 1));
        }
    return avg;
    }

    private int[] lastAvg(int[] nums) {
    int n = nums.length;
    int[] avg = new int[n];
    long suffixSum = 0;

        for (int i = n - 2; i >= 0; i--) {
            suffixSum += nums[i + 1];
            int count = n - i - 1;
            avg[i] = (int)(suffixSum / count);
        }
    return avg;
    }

}