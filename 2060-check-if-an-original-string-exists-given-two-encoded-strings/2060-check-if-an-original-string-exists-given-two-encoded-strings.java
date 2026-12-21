class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        // Max possible difference between wildcard lengths is under 1000
        // (at most 3 consecutive digits -> max 999). Offset by 1000 for array indexing.
        memo = new Boolean[n1 + 1][n2 + 1][2005];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();

        // Base case: both strings reached the end with no leftover wildcard difference
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> parse up to 3 consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse up to 3 consecutive digits
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: Both are letters (or one string is at the end)
        else {
            if (diff > 0) {
                // s1 has extra wildcard length; consume one letter from s2
                if (j < n2) {
                    res = dfs(s1, s2, i, j + 1, diff - 1);
                }
            } else if (diff < 0) {
                // s2 has extra wildcard length; consume one letter from s1
                if (i < n1) {
                    res = dfs(s1, s2, i + 1, j, diff + 1);
                }
            } else {
                // diff == 0: both letters must match directly
                if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                    res = dfs(s1, s2, i + 1, j + 1, 0);
                }
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
