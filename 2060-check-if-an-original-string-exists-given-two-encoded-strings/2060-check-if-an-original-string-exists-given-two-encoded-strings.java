import java.util.*;

class Solution {
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        memo = new HashMap<>();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Process numbers in s1
        int num = 0;

        for (int k = i; k < s1.length()
                && k < i + 3
                && Character.isDigit(s1.charAt(k)); k++) {

            num = num * 10 + s1.charAt(k) - '0';

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                memo.put(key, true);
                return true;
            }
        }

        // Process numbers in s2
        num = 0;

        for (int k = j; k < s2.length()
                && k < j + 3
                && Character.isDigit(s2.charAt(k)); k++) {

            num = num * 10 + s2.charAt(k) - '0';

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                memo.put(key, true);
                return true;
            }
        }

        // Match letters when diff is zero
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                memo.put(key, true);
                return true;
            }
        }

        // Consume unmatched letters from s1
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                memo.put(key, true);
                return true;
            }
        }

        // Consume unmatched letters from s2
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}
