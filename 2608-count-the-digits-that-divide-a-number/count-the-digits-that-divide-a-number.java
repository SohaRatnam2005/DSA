class Solution {
    public int countDigits(int num) {
        int copy = num ;
        int count = 0 ;
        while(copy != 0){
            int x = copy %10;
            if(num % x == 0 ){
                count++;
            }
            copy = copy/10;
        }
        return count ;
    }
}