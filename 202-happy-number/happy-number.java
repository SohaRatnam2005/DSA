class Solution {
    public boolean isHappy(int n) {
      int slow = n ;
      int fast = n ;
      do{
        slow = getsquare(slow);
        fast = getsquare(getsquare(fast));
      }
      while( slow != fast);

      return slow == 1 ;
    }
    private int getsquare(int n){
        int sum = 0 ;
        while(n != 0){
            int a = n % 10 ;
            sum += a * a;
            n = n/10;
        }
        return sum ;
    }
}