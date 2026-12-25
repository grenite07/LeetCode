class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            // Check whether this combination is possible
            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int[] bulbs = new int[Math.min(n, 6)];

            // Initially all bulbs are ON
            Arrays.fill(bulbs, 1);

            for (int i = 0; i < bulbs.length; i++) {
                int pos = i + 1;

                // Button 1: Flip all bulbs
                if ((mask & 1) != 0) {
                    bulbs[i] ^= 1;
                }

                // Button 2: Flip even bulbs
                if ((mask & 2) != 0 && pos % 2 == 0) {
                    bulbs[i] ^= 1;
                }

                // Button 3: Flip odd bulbs
                if ((mask & 4) != 0 && pos % 2 == 1) {
                    bulbs[i] ^= 1;
                }

                // Button 4: Flip bulbs at positions 1, 4, 7...
                if ((mask & 8) != 0 && (pos - 1) % 3 == 0) {
                    bulbs[i] ^= 1;
                }
            }

            int state = 0;

            for (int i = 0; i < bulbs.length; i++) {
                state = (state << 1) | bulbs[i];
            }

            set.add(state);
        }

        return set.size();
    }
}
