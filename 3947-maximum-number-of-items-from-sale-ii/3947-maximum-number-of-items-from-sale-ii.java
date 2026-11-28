import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Count how many items have factors divisible by i
        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i; j <= maxFactor; j += i) {
                freq[i] += (j == i ? 0 : freq[j]);
            }
        }

        // Store profitable bonus purchases by price
        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int gain = freq[factor] - 1;

            if (gain > 0 && price < 2L * minPrice) {
                map.put(price,
                    map.getOrDefault(price, 0L) + gain);
            }
        }

        long remaining = budget;
        long ans = 0;

        // Buy cheapest bonus-generating items first
        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();

            long take = Math.min(count, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Spend remaining budget on cheapest items
        ans += remaining / minPrice;

        return (int) ans;
    }
}