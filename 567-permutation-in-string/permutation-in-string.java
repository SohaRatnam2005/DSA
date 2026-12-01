class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0 ;
        int right = s1.length()-1;
        HashMap<Character,Integer> map1 = new HashMap<>();
        for(char ch : s1.toCharArray()){
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        while( right < s2.length()){
            HashMap<Character,Integer> map2 = new HashMap<>();
            for(int i = left ; i <= right ; i++){
                map2.put(s2.charAt(i),map2.getOrDefault(s2.charAt(i),0)+1);
            }
            if(map1.equals(map2)){
                return true ;
            }
            left++;
            right++;
        }
        return false ;
    }
}