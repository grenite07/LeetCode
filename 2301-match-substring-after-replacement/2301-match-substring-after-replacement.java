class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[128][128];

        // Store replacement mappings
        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        // Check every possible starting position
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Same character needs no replacement
                if (a == b) {
                    continue;
                }

                // Check if replacement is possible
                if (!canReplace[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
