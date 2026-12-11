class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        // Find earliest matching positions
        prefix[0] = 0;

        for (int i = 0; i < n; i++) {
            int pos = t.indexOf(s.charAt(i), prefix[i]);

            prefix[i + 1] = (pos == -1) ? m + 1 : pos + 1;
        }

        // Already a subsequence
        if (prefix[n] <= m) return true;

        // Find latest matching positions
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int pos = t.lastIndexOf(s.charAt(i), suffix[i + 1] - 1);

            suffix[i] = pos;
        }

        // Try replacing each character once
        for (int i = 0; i < n; i++) {
            if (prefix[i] <= m &&
                suffix[i + 1] != -1 &&
                prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}



