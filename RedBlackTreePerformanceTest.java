public class RedBlackTreePerformanceTest {

    public static void main(String[] args) {

        int[] testSizes = {10000, 50000, 100000};

        System.out.println("=== Red-Black Tree Performance Testing ===");

        for (int n : testSizes) {

            System.out.println("\n-----------------------------------");
            System.out.println("Testing with n = " + n);
            System.out.println("-----------------------------------");

            RedBlackTree<Integer, String> tree = new RedBlackTree<>();

            Runtime runtime = Runtime.getRuntime();
            runtime.gc();

            long memoryBefore = runtime.totalMemory() - runtime.freeMemory();

            // -----------------------------
            // INSERT TEST
            // -----------------------------
            long insertStart = System.nanoTime();

            for (int i = 1; i <= n; i++) {
                tree.insert(i, "Value-" + i);
            }

            long insertEnd = System.nanoTime();

            runtime.gc();
            long memoryAfterInsert = runtime.totalMemory() - runtime.freeMemory();

            // -----------------------------
            // SEARCH TEST
            // -----------------------------
            long searchStart = System.nanoTime();

            for (int i = 1; i <= n; i++) {
                tree.search(i);
            }

            long searchEnd = System.nanoTime();

            // -----------------------------
            // DELETE TEST
            // -----------------------------
            long deleteStart = System.nanoTime();

            for (int i = 1; i <= n; i++) {
                tree.delete(i);
            }

            long deleteEnd = System.nanoTime();

            // -----------------------------
            // METRICS
            // -----------------------------
            double insertTime = (insertEnd - insertStart) / 1_000_000.0;
            double searchTime = (searchEnd - searchStart) / 1_000_000.0;
            double deleteTime = (deleteEnd - deleteStart) / 1_000_000.0;

            long memoryUsedBytes = memoryAfterInsert - memoryBefore;
            double memoryUsedMB = memoryUsedBytes / (1024.0 * 1024.0);

            // -----------------------------
            // OUTPUT
            // -----------------------------
            System.out.printf("Insertion Time: %.3f ms%n", insertTime);
            System.out.printf("Search Time: %.3f ms%n", searchTime);
            System.out.printf("Deletion Time: %.3f ms%n", deleteTime);

            System.out.printf("Memory Used: %.3f MB%n", memoryUsedMB);

            System.out.println("\nAverage Per Operation:");

            System.out.printf("Insert Avg: %.6f ms/op%n", insertTime / n);
            System.out.printf("Search Avg: %.6f ms/op%n", searchTime / n);
            System.out.printf("Delete Avg: %.6f ms/op%n", deleteTime / n);

            System.out.println("Tree Empty After Delete: " + tree.isEmpty());
        }
    }
}