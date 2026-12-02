class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> list = new ArrayList<>();
        int high = greatest(candies);
        for(int i = 0 ; i < candies.length ; i++){
           list.add( extraCandies + candies[i] >= high );
        }
        return list ;
    }
    private int greatest(int[] arr){
        int x = Integer.MIN_VALUE;
        for(int num : arr){
            if( num > x){
                x = num ;
            }
        }
        return x ;
    }
}