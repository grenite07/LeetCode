import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        long max1 = 0, max2 = 0;

        // Find two largest absolute values
        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        // Maximum product after replacement
        long replaceProduct = 100000L * max1 * max2;

        if (n == 3) {
            return replaceProduct;
        }

        // Find maximum product without replacement
        int[] arr = nums.clone();
        Arrays.sort(arr);

        long p1 = (long) arr[n - 1] * arr[n - 2] * arr[n - 3];

        long p2 = (long) arr[0] * arr[1] * arr[n - 1];

        long originalProduct = Math.max(p1, p2);

        return Math.max(replaceProduct, originalProduct);
    }
}
