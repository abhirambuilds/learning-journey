class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] pref = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                j++;
                pref[i + 1] = j;
            } else {
                for (int k = i + 1; k <= n; k++) {
                    pref[k] = -1;
                }
                break;
            }
        }

        if (pref[n] != -1) {
            return true;
        }

        int[] suff = new int[n + 1];
        suff[n] = m;
        int r = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (r >= 0 && t.charAt(r) != s.charAt(i)) {
                r--;
            }
            if (r >= 0) {
                suff[i] = r;
                r--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suff[k] = -1;
                }
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            if (pref[i] != -1 && suff[i + 1] != -1 && pref[i] < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
