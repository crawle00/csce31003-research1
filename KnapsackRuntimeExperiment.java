import java.util.*;

public class KnapsackRuntimeExperiment {

    static class Item {
        int weight;
        int value;

        Item(int weight, int value) {
            this.weight = weight;
            this.value = value;
        }
    }

    public static int greedyKnapsack(List<Item> items, int capacity) {
        items.sort((a, b) -> Double.compare(
                (double)b.value / b.weight,
                (double)a.value / a.weight));

        int totalValue = 0;
        int remaining = capacity;

        for (Item item : items) {
            if (item.weight <= remaining) {
                remaining -= item.weight;
                totalValue += item.value;
            }
        }
        return totalValue;
    }

    public static int dynamicKnapsack(List<Item> items, int capacity) {
        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                if (item.weight <= w) {
                    dp[i][w] = Math.max(dp[i - 1][w],
                            dp[i - 1][w - item.weight] + item.value);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][capacity];
    }

    public static List<Item> generateItems(int count, Random rand) {
        List<Item> items = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            int weight = rand.nextInt(100) + 1;
            int value = rand.nextInt(100) + 1;
            items.add(new Item(weight, value));
        }

        return items;
    }

    public static void main(String[] args) {
        int[] itemCounts = {10, 25, 50, 100, 250, 500, 1000};
        int trials = 300;
        StringBuilder quality = new StringBuilder("Items\tAvgGap(%)\tOptimalRate(%)\n");

        System.out.println("Items\tGreedy(ms)\tDynamic(ms)");

        for (int itemCount : itemCounts) {
            long greedyTime = 0;
            long dynamicTime = 0;
            double gapSum = 0;
            int optimalCount = 0;

            for (int t = 0; t < trials; t++) {
                Random rand = new Random(t);
                List<Item> items = generateItems(itemCount, rand);

                int totalWeight = items.stream().mapToInt(i -> i.weight).sum();
                int capacity = totalWeight / 2;

                List<Item> greedyItems = new ArrayList<>(items);

                long startGreedy = System.nanoTime();
                greedyKnapsack(greedyItems, capacity);
                long endGreedy = System.nanoTime();

                long startDynamic = System.nanoTime();
                dynamicKnapsack(items, capacity);
                long endDynamic = System.nanoTime();

                greedyTime += (endGreedy - startGreedy);
                dynamicTime += (endDynamic - startDynamic);

                int greedyValue = greedyKnapsack(greedyItems, capacity);
                int optValue = dynamicKnapsack(items, capacity);
                if (optValue > 0) {
                    gapSum += (optValue - greedyValue) * 100.0 / optValue;
                }
                if (greedyValue == optValue) {
                    optimalCount++;
                }
            }

            double avgGreedyMs = greedyTime / (trials * 1_000_000.0);
            double avgDynamicMs = dynamicTime / (trials * 1_000_000.0);

            System.out.printf("%d\t%.4f\t\t%.4f%n",
                    itemCount,
                    avgGreedyMs,
                    avgDynamicMs);

            double avgGap = gapSum / trials;
            double optimalRate = optimalCount * 100.0 / trials;
            quality.append(String.format("%d\t%.4f\t%.2f%n", itemCount, avgGap, optimalRate));
        }

        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("quality.tsv"), quality.toString());
        } catch (java.io.IOException e) {
            System.err.println("Could not write quality.tsv: " + e.getMessage());
        }
    }
}