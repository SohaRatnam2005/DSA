class Solution {
    public long appealSum(String s) {

        int n = s.length();
        long totalAppeal = 0;
        
        // Store the last seen index of each character ('a' to 'z')
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        
        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            
            // Number of valid starting points * number of valid ending points
            long leftChoices = i - lastPos[charIdx];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            // Update the last seen position for this character
            lastPos[charIdx] = i;
        }
        
        return totalAppeal;
    
    }
}