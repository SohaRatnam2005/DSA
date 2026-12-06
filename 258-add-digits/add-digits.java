class Solution {
    public int addDigits(int num) {
        int sum = 0 ;
        while(num != 0 ){
            
            int x = num % 10 ;
            num = num / 10 ;
            sum += x ;
            if(sum > 9){
                int a = sum % 10 ;
                sum = sum /10;
                sum += a ;
            }
        }
        return sum ;
    }
}