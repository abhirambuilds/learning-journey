class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Store valid directional replacements in an ASCII lookup table
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int sLen = s.length();
        int subLen = sub.length();

        // Slide a window of size subLen across string s
        for (int i = 0; i <= sLen - subLen; i++) {
            if (isMatch(s, sub, i, canReplace)) {
                return true;
            }
        }

        return false;
    }

    private boolean isMatch(String s, String sub, int startIndex, boolean[][] canReplace) {
        for (int j = 0; j < sub.length(); j++) {
            char sChar = s.charAt(startIndex + j);
            char subChar = sub.charAt(j);

            // Characters must either match directly or have a valid replacement rule
            if (sChar != subChar && !canReplace[subChar][sChar]) {
                return false;
            }
        }
        return true;
    }
}
