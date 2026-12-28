class Solution {
    public boolean isPalindrome(int x) {
      if(reverse(x) == x) return true ;
      return false ;
    }
    private int reverse(int x){
        int digit = 0 ;
        while( x > 0 ){
            int rem = x % 10 ;
            digit = digit * 10 + rem ;
            x = x / 10 ;
        }
        return digit ;
        
    }
}