import java.util.Scanner;

public class Main {

    /**
     *  Class to test our implementation of Red Black Tree
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        System.out.println("=== Red-Black Tree Interactive Tester ===");

        while (true) {

            System.out.println("\nChoose an operation:");

            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Print Tree");
            System.out.println("5. Inorder Traversal");
            System.out.println("6. Min / Max");
            System.out.println("7. Validate Tree");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    while (true) {
                        System.out.println("Enter key to insert: ");
                        int insertKey = sc.nextInt();
                        if (insertKey == -1){
                            System.out.println("Exiting the insertion");
                            break;
                        }
                        tree.insert(insertKey, "Value-" + insertKey);
                        System.out.println("Inserted " + insertKey);
                        // Checking if the Tree is valid after each insertion
                        if (!tree.isValidRedBlackTree()) {
                            System.out.println("Tree violated properties after inserting " + insertKey);
                            return;
                        }
                        System.out.println("Enter -1 to exit");
                    }
                    break;

                case 2:
                    System.out.print("Enter key to delete: ");
                    int deleteKey = sc.nextInt();
                    String removed = tree.delete(deleteKey);
                    if (removed == null) {
                        System.out.println("Key not found.");
                    } else {
                        System.out.println("Deleted key: " + deleteKey);
                    }
                    break;

                case 3:
                    System.out.print("Enter key to search: ");
                    int searchKey = sc.nextInt();
                    String value = tree.search(searchKey);
                    if (value == null) {
                        System.out.println("Key not found.");
                    } else {
                        System.out.println("Found: " + value);
                    }
                    break;

                case 4:
                    System.out.println("\nTree structure:");
                    tree.printTree();
                    break;

                case 5:
                    System.out.println("Inorder Traversal (sorted):");
                    Comparable[] keys = tree.inorderKeys();
                    for (Comparable key : keys) {
                        System.out.print(key + " ");
                    }
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Minimum key: " + tree.minimum());
                    System.out.println("Maximum key: " + tree.maximum());
                    break;

                case 7:
                    if (tree.isValidRedBlackTree()) {
                        System.out.println("Tree is a valid Red-Black Tree");
                    } else {
                        System.out.println("Tree violates Red-Black properties");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}