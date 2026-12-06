class Solution {
    public int sumOfMultiples(int n) {
        int sum = 0 ;
        for(int i= 1 ; i <=n; i++){
            if(div3(i) || div5(i) || div7(i)){
                sum+= i ;
            }
        }
        return sum ;
    }
    private boolean div3(int num){
        if(num % 3 != 0 ){
            return false ;
        }
        return true;
    }
    private boolean div5(int num){
        if(num % 5 != 0 ){
            return false ;
        }
        return true;
    }
    private boolean div7(int num){
        if(num % 7 != 0 ){
            return false ;
        }
        return true;
    }
}