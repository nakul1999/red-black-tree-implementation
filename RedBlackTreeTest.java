/**
 * RedBlackTreeTest.java
 *
 * Comprehensive test program for the RedBlackTree implementation.
 * Covers insertion, search, deletion, edge cases, and tree validation.
 *
 * Each test prints PASS or FAIL with a description so results are easy to read.
 *
 * Run with:
 *   javac RedBlackTree.java RedBlackTreeTest.java
 *   java RedBlackTreeTest
 *
 * @author Student Implementation (AI-assisted)
 * @version 1.0
 */
public class RedBlackTreeTest {

    // Simple test counters
    private static int passed = 0;
    private static int failed = 0;

    // -----------------------------------------------------------------------
    // Main entry point
    // -----------------------------------------------------------------------

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   Red-Black Tree — Test Suite");
        System.out.println("============================================\n");

        testEmptyTree();
        testSingleInsertion();
        testMultipleInsertions();
        testDuplicateKeyUpdate();
        testSearch();
        testContains();
        testMinMax();
        testInorderTraversal();
        testDeletion();
        testDeleteRoot();
        testDeleteAllElements();
        testRBPropertiesAfterInsertions();
        testRBPropertiesAfterDeletions();
        testNullKeyThrowsException();
        testStringKeys();
        testLargeDataset();

        // Final summary
        System.out.println("\n============================================");
        System.out.printf("  Results: %d PASSED  |  %d FAILED%n", passed, failed);
        System.out.println("============================================");

        if (failed == 0) {
            System.out.println("  All tests passed! ✓");
        } else {
            System.out.println("  Some tests FAILED. Review output above.");
        }
    }

    // -----------------------------------------------------------------------
    // Test cases
    // -----------------------------------------------------------------------

    /**
     * Test 1: Empty tree behaviour
     */
    static void testEmptyTree() {
        printHeader("Test 1: Empty Tree");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        check("isEmpty() returns true on new tree",     tree.isEmpty());
        check("size() returns 0 on new tree",           tree.size() == 0);
        check("search() returns null on empty tree",    tree.search(5) == null);
        check("contains() returns false on empty tree", !tree.contains(5));
        check("minimum() returns null on empty tree",   tree.minimum() == null);
        check("maximum() returns null on empty tree",   tree.maximum() == null);
        check("isValidRedBlackTree() on empty tree",    tree.isValidRedBlackTree());
    }

    /**
     * Test 2: Single insertion
     */
    static void testSingleInsertion() {
        printHeader("Test 2: Single Insertion");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.insert(10, "ten");

        check("size() == 1 after one insert",             tree.size() == 1);
        check("isEmpty() == false after insert",          !tree.isEmpty());
        check("search(10) returns 'ten'",                 "ten".equals(tree.search(10)));
        check("contains(10) is true",                      tree.contains(10));
        check("minimum() == 10",                           tree.minimum() == 10);
        check("maximum() == 10",                           tree.maximum() == 10);
        check("RB properties valid after single insert",  tree.isValidRedBlackTree());
    }

    /**
     * Test 3: Multiple insertions in ascending, descending, and random order
     */
    static void testMultipleInsertions() {
        printHeader("Test 3: Multiple Insertions");

        // Ascending order — triggers right-heavy rotations
        RedBlackTree<Integer, String> tree1 = new RedBlackTree<>();
        int[] ascending = {1, 2, 3, 4, 5, 6, 7};
        for (int k : ascending) tree1.insert(k, "v" + k);
        check("size == 7 after ascending inserts",     tree1.size() == 7);
        check("RB valid after ascending inserts",      tree1.isValidRedBlackTree());

        // Descending order — triggers left-heavy rotations
        RedBlackTree<Integer, String> tree2 = new RedBlackTree<>();
        int[] descending = {7, 6, 5, 4, 3, 2, 1};
        for (int k : descending) tree2.insert(k, "v" + k);
        check("size == 7 after descending inserts",    tree2.size() == 7);
        check("RB valid after descending inserts",     tree2.isValidRedBlackTree());

        // Random order
        RedBlackTree<Integer, String> tree3 = new RedBlackTree<>();
        int[] random = {4, 2, 6, 1, 3, 5, 7};
        for (int k : random) tree3.insert(k, "v" + k);
        check("size == 7 after random inserts",        tree3.size() == 7);
        check("RB valid after random inserts",         tree3.isValidRedBlackTree());
        check("search(3) == 'v3' in random tree",      "v3".equals(tree3.search(3)));
    }

    /**
     * Test 4: Duplicate key updates value
     */
    static void testDuplicateKeyUpdate() {
        printHeader("Test 4: Duplicate Key Update");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.insert(5, "five");
        tree.insert(5, "FIVE_UPDATED");

        check("size stays 1 after duplicate insert",   tree.size() == 1);
        check("search(5) returns updated value",       "FIVE_UPDATED".equals(tree.search(5)));
        check("RB valid after duplicate insert",       tree.isValidRedBlackTree());
    }

    /**
     * Test 5: Search returns correct values
     */
    static void testSearch() {
        printHeader("Test 5: Search");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.insert(10, "ten");
        tree.insert(20, "twenty");
        tree.insert(5,  "five");

        check("search(10) == 'ten'",       "ten".equals(tree.search(10)));
        check("search(20) == 'twenty'",    "twenty".equals(tree.search(20)));
        check("search(5)  == 'five'",      "five".equals(tree.search(5)));
        check("search(99) == null",        tree.search(99) == null);
        check("search(-1) == null",        tree.search(-1) == null);
    }

    /**
     * Test 6: contains() method
     */
    static void testContains() {
        printHeader("Test 6: Contains");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        int[] keys = {15, 6, 3, 7, 2, 4, 13, 9, 18, 17, 20};
        for (int k : keys) tree.insert(k, "v" + k);

        check("contains(15) == true",  tree.contains(15));
        check("contains(9)  == true",  tree.contains(9));
        check("contains(20) == true",  tree.contains(20));
        check("contains(2)  == true",  tree.contains(2));
        check("contains(99) == false", !tree.contains(99));
        check("contains(1)  == false", !tree.contains(1));
    }

    /**
     * Test 7: Minimum and maximum
     */
    static void testMinMax() {
        printHeader("Test 7: Minimum and Maximum");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        int[] keys = {10, 5, 20, 1, 15, 30};
        for (int k : keys) tree.insert(k, "v" + k);

        check("minimum() == 1",  tree.minimum() == 1);
        check("maximum() == 30", tree.maximum() == 30);

        // Insert new extremes
        tree.insert(0,  "zero");
        tree.insert(100,"hundred");
        check("minimum() == 0 after inserting 0",    tree.minimum() == 0);
        check("maximum() == 100 after inserting 100",tree.maximum() == 100);
    }

    /**
     * Test 8: In-order traversal returns sorted keys
     */
    static void testInorderTraversal() {
        printHeader("Test 8: In-Order Traversal");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        int[] keys = {5, 3, 7, 1, 4, 6, 8};
        for (int k : keys) tree.insert(k, "v" + k);

        Comparable[] result = tree.inorderKeys();
        boolean sorted = true;
        for (int i = 1; i < result.length; i++) {
            if (result[i].compareTo(result[i-1])<0) { sorted = false; break; }
        }
        check("inorderKeys() returns sorted array",        sorted);
        check("inorderKeys() has correct length (7)",      result.length == 7);
        check("inorderKeys()[0] is minimum (1)",           result[0].equals(1));
        check("inorderKeys()[last] is maximum (8)",        result[result.length-1].equals(8));
    }

    /**
     * Test 9: Deletion — various cases
     */
    static void testDeletion() {
        printHeader("Test 9: Deletion");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        int[] keys = {15, 6, 3, 7, 2, 4, 13, 9, 18, 17, 20};
        for (int k : keys) tree.insert(k, "v" + k);

        // Delete a leaf node
        String val = tree.delete(2);
        check("delete(2) returns 'v2'",         "v2".equals(val));
        check("contains(2) == false after del", !tree.contains(2));
        check("size decremented after delete",  tree.size() == 10);
        check("RB valid after deleting leaf",   tree.isValidRedBlackTree());

        // Delete a node with one child
        tree.delete(13);   // 13 has one child (9)
        check("contains(13) false after del",   !tree.contains(13));
        check("RB valid after one-child del",   tree.isValidRedBlackTree());

        // Delete a node with two children
        tree.delete(6);   // 6 has two children (3 and 7)
        check("contains(6) false after del",    !tree.contains(6));
        check("RB valid after two-child del",   tree.isValidRedBlackTree());

        // Delete non-existent key
        String missing = tree.delete(999);
        check("delete(999) returns null",        missing == null);
        check("size unchanged for missing del",  tree.size() == 8);
    }

    /**
     * Test 10: Delete the root
     */
    static void testDeleteRoot() {
        printHeader("Test 10: Delete Root");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.insert(10, "ten");
        tree.insert(5,  "five");
        tree.insert(15, "fifteen");

        Integer rootKey = tree.minimum() == 5 ? 10 : tree.minimum();
        // The root after inserting 5,10,15 is 10
        tree.delete(10);

        check("size == 2 after root deletion",  tree.size() == 2);
        check("contains(10) false",             !tree.contains(10));
        check("contains(5) still true",          tree.contains(5));
        check("contains(15) still true",         tree.contains(15));
        check("RB valid after root deletion",    tree.isValidRedBlackTree());
    }

    /**
     * Test 11: Delete all elements one by one
     */
    static void testDeleteAllElements() {
        printHeader("Test 11: Delete All Elements");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        int[] keys = {5, 3, 7, 1, 4, 6, 8};
        for (int k : keys) tree.insert(k, "v" + k);

        for (int k : keys) {
            tree.delete(k);
            check("RB valid after deleting " + k, tree.isValidRedBlackTree());
        }
        check("isEmpty() == true after deleting all",  tree.isEmpty());
        check("size() == 0 after deleting all",         tree.size() == 0);
    }

    /**
     * Test 12: RB properties hold after many insertions
     */
    static void testRBPropertiesAfterInsertions() {
        printHeader("Test 12: RB Properties After Insertions");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        // Insert 1..50 in sorted order (worst case for a plain BST)
        for (int i = 1; i <= 50; i++) {
            tree.insert(i, "v" + i);
        }
        check("RB valid after 50 ascending inserts", tree.isValidRedBlackTree());
        check("size == 50",                           tree.size() == 50);
        check("minimum == 1",                         tree.minimum() == 1);
        check("maximum == 50",                        tree.maximum() == 50);
    }

    /**
     * Test 13: RB properties hold after many deletions
     */
    static void testRBPropertiesAfterDeletions() {
        printHeader("Test 13: RB Properties After Deletions");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        for (int i = 1; i <= 30; i++) tree.insert(i, "v" + i);

        // Delete even numbers
        for (int i = 2; i <= 30; i += 2) tree.delete(i);
        check("RB valid after deleting even numbers", tree.isValidRedBlackTree());
        check("size == 15 after deleting 15 evens",   tree.size() == 15);
        check("contains(2)  false",                   !tree.contains(2));
        check("contains(1)  true",                    tree.contains(1));
        check("contains(29) true",                    tree.contains(29));
    }

    /**
     * Test 14: Null key throws IllegalArgumentException
     */
    static void testNullKeyThrowsException() {
        printHeader("Test 14: Null Key Exception");
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        boolean threw = false;
        try {
            tree.insert(null, "value");
        } catch (IllegalArgumentException e) {
            threw = true;
        }
        check("insert(null) throws IllegalArgumentException", threw);
    }

    /**
     * Test 15: String keys (tests generic type parameter)
     */
    static void testStringKeys() {
        printHeader("Test 15: String Keys (Generic Type)");
        RedBlackTree<String, Integer> tree = new RedBlackTree<>();
        tree.insert("banana", 2);
        tree.insert("apple",  1);
        tree.insert("cherry", 3);
        tree.insert("date",   4);

        check("search('apple')  == 1",          tree.search("apple")  == 1);
        check("search('cherry') == 3",          tree.search("cherry") == 3);
        check("minimum() == 'apple'",           "apple".equals(tree.minimum()));
        check("maximum() == 'date'",            "date".equals(tree.maximum()));
        check("RB valid with String keys",      tree.isValidRedBlackTree());

        tree.delete("banana");
        check("contains('banana') false",       !tree.contains("banana"));
        check("RB valid after String delete",   tree.isValidRedBlackTree());
    }

    /**
     * Test 16: Large dataset performance and correctness
     */
    static void testLargeDataset() {
        printHeader("Test 16: Large Dataset (1000 elements)");
        RedBlackTree<Integer, Integer> tree = new RedBlackTree<>();

        // Insert 1000 elements in shuffled order using a deterministic shuffle
        int n = 1000;
        int[] data = new int[n];
        for (int i = 0; i < n; i++) data[i] = i + 1;

        // Fisher-Yates shuffle with fixed seed (deterministic)
        long seed = 42L;
        for (int i = n - 1; i > 0; i--) {
            seed = (seed * 6364136223846793005L + 1442695040888963407L);
            int j = (int) (Math.abs(seed) % (i + 1));
            int tmp = data[i]; data[i] = data[j]; data[j] = tmp;
        }

        for (int v : data) tree.insert(v, v * 10);

        check("size == 1000 after large insert",     tree.size() == n);
        check("RB valid after 1000 inserts",         tree.isValidRedBlackTree());
        check("search(500) == 5000",                 tree.search(500) == 5000);
        check("minimum() == 1",                      tree.minimum() == 1);
        check("maximum() == 1000",                   tree.maximum() == 1000);

        // Delete 500 elements
        for (int i = 1; i <= 500; i++) tree.delete(i);
        check("size == 500 after deleting 500",      tree.size() == 500);
        check("RB valid after 500 deletions",        tree.isValidRedBlackTree());
        check("contains(1)   == false",              !tree.contains(1));
        check("contains(501) == true",               tree.contains(501));

        // Visual inspection of final tree structure
        System.out.println("\n  [Tree structure after 500 inserts + 500 deletions]");
        System.out.println("  (showing first 15 keys in-order)");
        Comparable[] keys = tree.inorderKeys();
        System.out.print("  Keys: ");
        for (int i = 0; i < Math.min(15, keys.length); i++) {
            System.out.print(keys[i] + (i < 14 ? ", " : " ..."));
        }
        System.out.println();
    }

    // -----------------------------------------------------------------------
    //  UTILITY METHODS
    // -----------------------------------------------------------------------

    /** Prints a section header */
    private static void printHeader(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    /** Checks a boolean condition and prints PASS/FAIL */
    private static void check(String description, boolean condition) {
        if (condition) {
            System.out.println("  [PASS] " + description);
            passed++;
        } else {
            System.out.println("  [FAIL] " + description);
            failed++;
        }
    }
}
