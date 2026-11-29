
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        // Find maximum factor and minimum price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 1: Frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 2: Count items whose factors are multiples of f
        for (int f = 1; f <= maxFactor; f++) {
            for (int j = 2 * f; j <= maxFactor; j += f) {
                freq[f] += freq[j];
            }
        }

        // Step 3: Sort items by price
        Arrays.sort(items, (a, b) -> 
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long ans = 0;

        // Step 4: Buy useful items that provide free copies
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // Two cheapest normal items are better or equal
            if (price >= 2L * minPrice) {
                break;
            }

            // Maximum number of free copies this type can provide
            int gain = freq[factor] - 1;

            if (gain == 0) {
                continue;
            }

            // Buy as many bonus copies as possible
            long take = Math.min(gain, remaining / price);

            ans += 2 * take;
            remaining -= take * price;
        }

        // Step 5: Spend remaining budget on cheapest item
        ans += remaining / minPrice;

        return (int) ans;
    }
}
