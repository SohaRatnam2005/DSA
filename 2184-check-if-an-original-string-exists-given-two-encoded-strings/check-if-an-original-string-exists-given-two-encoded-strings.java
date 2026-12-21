class Solution {
    private Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
            int n = s1.length();
            int m = s2.length();
            memo = new Boolean[n + 1][m + 1][2005];
            return dfs(0, 0, 0, s1, s2);
    }
    private boolean dfs(int i, int j, int diff, String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> expand all possible numeric interpretations
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val, s1, s2)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> expand all possible numeric interpretations
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val, s1, s2)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Both are at letters (or end of string) and lengths are balanced
        if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                return memo[i][j][diff + 1000] = dfs(i + 1, j + 1, 0, s1, s2);
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 4: s1 has extra wildcard length (diff > 0), consume a letter from s2
        if (diff > 0) {
            if (j < m) {
                return memo[i][j][diff + 1000] = dfs(i, j + 1, diff - 1, s1, s2);
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 5: s2 has extra wildcard length (diff < 0), consume a letter from s1
        if (i < n) {
            return memo[i][j][diff + 1000] = dfs(i + 1, j, diff + 1, s1, s2);
        }
        return memo[i][j][diff + 1000] = false;
    }
}