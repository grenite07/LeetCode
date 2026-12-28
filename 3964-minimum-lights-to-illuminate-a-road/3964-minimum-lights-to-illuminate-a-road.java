class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Calculate coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] visible = new boolean[n];
        int cover = 0;

        // Mark already illuminated positions
        for (int i = 0; i < n; i++) {
            cover += diff[i];
            visible[i] = cover > 0;
        }

        int ans = 0;
        int i = 0;

        // Greedy placement of additional bulbs
        while (i < n) {
            if (visible[i]) {
                i++;
                continue;
            }

            // Place bulb as far right as possible
            int pos = Math.min(i + 1, n - 1);

            ans++;

            int left = Math.max(0, pos - 1);
            int right = Math.min(n - 1, pos + 1);

            for (int j = left; j <= right; j++) {
                visible[j] = true;
            }

            i++;
        }

        return ans;
    }
}