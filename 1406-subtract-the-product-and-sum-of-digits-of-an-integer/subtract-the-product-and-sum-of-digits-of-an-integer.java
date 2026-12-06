class Solution {
    public int subtractProductAndSum(int n) {
        int add = 0 ;
        int product = 1 ;
        while(n != 0){
            int x = n % 10 ;
            n /= 10 ;
            product *= x;
            add += x ;
        }
        int res = product - add ;
        return res ;
    }
}