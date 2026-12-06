class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < words.length ; i++){
            boolean hasChar = words[i].indexOf(x) != -1 ;
           if(hasChar){
            list.add(i);
           }     
        } 
        return list ; 
    }
}