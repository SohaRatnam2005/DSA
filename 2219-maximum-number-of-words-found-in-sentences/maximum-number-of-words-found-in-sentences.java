class Solution {
    public int mostWordsFound(String[] sentences) {
        int max_words = 0 ;
     for(String s : sentences ){
        String[] words = s.trim().split("\\s+");
        max_words = Math.max(max_words , words.length);
     } 
     return max_words ; 
    }
}