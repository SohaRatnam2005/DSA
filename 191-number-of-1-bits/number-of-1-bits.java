class Solution {
    public int hammingWeight(int n) {
        String dig = Integer.toBinaryString(n);
        int count = 0 ;
        for(int i = 0 ; i < dig.length(); i++){
            if(dig.charAt(i) == '1') {
                count++;
            }
        }
        return count ;
    }
}