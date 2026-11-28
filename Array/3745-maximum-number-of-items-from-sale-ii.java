
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int max = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            max = Math.max(max, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] freq = new int[max + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int i = 1; i <= max; i++) {
            for (int j = i; j <= max; j += i) {
                freq[i] += (j == i ? 0 : freq[j]);
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long rem = budget;
        long ansh = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            int gain = freq[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            long take = Math.min(gain, rem / price);

            ansh += take * 2;
            rem -= take * price;
        }

        ansh += rem / minPrice;

        return (int) ansh;
    }
}
