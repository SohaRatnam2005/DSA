class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumOdd = n * n;
        int evensum = n*(n+1);

        while(evensum != 0){
            int temp = evensum  ;
            evensum = sumOdd % evensum ;
            sumOdd = temp ;
        }
        return sumOdd ;

    }
}