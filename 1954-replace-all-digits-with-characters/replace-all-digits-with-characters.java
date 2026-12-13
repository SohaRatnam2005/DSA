class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < s.length() ; i++){
            if(i % 2 != 0){
                char c = s.charAt(i-1);
                int ch = Character.getNumericValue(s.charAt(i));
                sb.append(shift(c,ch));
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
    private char shift(char c , int x){
         return (char) (c + x);
    }
}