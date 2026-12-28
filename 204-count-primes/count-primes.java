class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        boolean[] isComposite = new boolean[n];
        int count = 0;
        
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;
                
                // Mark all multiples of i starting from i * i
                // Use (long) to prevent integer overflow when i * i > Integer.MAX_VALUE
                if ((long) i * i < n) {
                    for (int j = i * i; j < n; j += i) {
                        isComposite[j] = true;
                    }
                }
            }
        }
        
        return count;
    }
}
