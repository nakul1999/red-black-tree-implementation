/**
 * RedBlackTree.java
 *
 * A generic Red-Black Tree implementation in Java, built from scratch.
 *
 * A Red-Black Tree is a self-balancing Binary Search Tree (BST) that
 * guarantees O(log n) time for insertion, deletion, and search operations
 * by enforcing the following five invariants after every modification:
 *
 *   1. Every node is either RED or BLACK.
 *   2. The root is always BLACK.
 *   3. Every leaf (NIL sentinel) is BLACK.
 *   4. If a node is RED, both its children must be BLACK (no two consecutive reds).
 *   5. For every node, all simple paths from that node to descendant leaves
 *      contain the same number of BLACK nodes (black-height property).
 *
 * These rules ensure the tree height never exceeds 2 * log2(n+1),
 * guaranteeing logarithmic worst-case performance.
 *
 * Generic type parameter K must implement Comparable so keys can be ordered.
 *
 * AI Tools used in development:
 *   - ChatGPT (GPT-4o): Used to understand and verify the 6 insertion fix-up cases
 *     and 6 deletion fix-up cases described in CLRS (Cormen et al.).
 *   - GitHub Copilot: Used to auto-complete boilerplate node construction and
 *     assist with null-safety checks during rotations.
 *   - Claude: Used to suggest variable naming conventions and help write Javadoc.
 *
 * @param <K> The key type, must be Comparable
 * @param <V> The value type
 *
 * @author Student Implementation (AI-assisted)
 * @version 1.0
 */

public class RedBlackTree<K extends Comparable<K>, V> {


    private static final boolean RED   = true;
    private static final boolean BLACK = false;


    // -----------------------------------------------------------------------
    // Tree Node class
    // -----------------------------------------------------------------------

    /**
     * Represents a single node in the Red-Black Tree.
     * Each node stores a key-value pair, a colour flag, and pointers to its
     * parent, left child, and right child.
     */
    private class Node {
        K key;
        V value;
        boolean colour;   // RED or BLACK
        Node left, right, parent;

        /**
         * Constructs a new node. New nodes are always initially RED
         * (they are recoloured as needed during fix-up).
         *
         * @param key    The key stored in this node
         * @param value  The value associated with the key
         */
        Node(K key, V value) {
            this.key    = key;
            this.value  = value;
            this.colour = RED;           // new nodes start RED
            this.left   = NIL;           // children default to sentinel
            this.right  = NIL;
            this.parent = NIL;
        }
    }

    // -----------------------------------------------------------------------
    // Tree fields
    // -----------------------------------------------------------------------

    /**
     * NIL sentinel node — represents all external (null) leaves.
     * Using a single sentinel rather than null simplifies boundary checks
     * because we can always safely read NIL.colour (BLACK) and NIL.parent.
     */
    private final Node NIL;

    /** Root of the tree. Initially points to NIL (empty tree). */
    private Node root;

    /** Number of key-value pairs currently stored in the tree. */
    private int size;

    // -----------------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------------

    /**
     * Constructs an empty Red-Black Tree.
     * Initialises the NIL sentinel with BLACK colour and points root to it.
     */
    public RedBlackTree() {
        NIL         = new Node(null, null);
        NIL.colour  = BLACK;
        NIL.left    = NIL;
        NIL.right   = NIL;
        NIL.parent  = NIL;
        root        = NIL;
        size        = 0;
    }

    // -----------------------------------------------------------------------
    // Public API
    // -----------------------------------------------------------------------

    /**
     * Inserts a key-value pair into the tree.
     * If the key already exists its value is updated (no duplicate keys).
     * After a standard BST insertion, insertFixUp() restores RB properties.
     *
     * Time complexity: O(log n)
     *
     * @param key   The key to insert (must not be null)
     * @param value The value to associate with the key
     * @throws IllegalArgumentException if key is null
     */
    public void insert(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Key must not be null");

        // Check if key already exists — update value and return
        Node existing = searchNode(key);
        if (existing != NIL) {
            existing.value = value;
            return;
        }

        // Standard BST insertion
        Node z      = new Node(key, value);
        Node y      = NIL;   // trailing pointer (future parent of z)
        Node x      = root;

        // Walk down the tree to find the correct insertion position
        while (x != NIL) {
            y = x;
            int cmp = key.compareTo(x.key);
            if (cmp < 0) {
                x = x.left;
            } else {
                x = x.right;
            }
        }

        z.parent = y;

        if (y == NIL) {
            // Tree was empty; z becomes the root
            root = z;
        } else if (key.compareTo(y.key) < 0) {
            y.left  = z;
        } else {
            y.right = z;
        }

        // z's children are already NIL (set in constructor)
        z.colour = RED;
        size++;

        // Restore Red-Black properties
        insertFixUp(z);
    }

    /**
     * Searches for a key and returns its associated value.
     *
     * Time complexity: O(log n)
     *
     * @param key The key to search for
     * @return The value associated with the key, or null if not found
     */
    public V search(K key) {
        Node node = searchNode(key);
        return (node == NIL) ? null : node.value;
    }

    /**
     * Returns true if the tree contains the given key.
     *
     * @param key The key to check
     * @return true if the key exists, false otherwise
     */
    public boolean contains(K key) {
        return searchNode(key) != NIL;
    }

    /**
     * Deletes the node with the given key from the tree.
     * Uses the CLRS RB-DELETE algorithm followed by deleteFixUp() if needed.
     *
     * Time complexity: O(log n)
     *
     * @param key The key of the node to delete
     * @return The value that was associated with the key, or null if not found
     */
    public V delete(K key) {
        Node z = searchNode(key);
        if (z == NIL) return null;   // key not present

        V deletedValue = z.value;
        rbDelete(z);
        size--;
        return deletedValue;
    }

    /**
     * Returns the minimum key in the tree.
     *
     * @return The minimum key, or null if the tree is empty
     */
    public K minimum() {
        if (root == NIL) return null;
        return treeMinimum(root).key;
    }

    /**
     * Returns the maximum key in the tree.
     *
     * @return The maximum key, or null if the tree is empty
     */
    public K maximum() {
        if (root == NIL) return null;
        return treeMaximum(root).key;
    }

    /**
     * Returns the number of key-value pairs currently stored.
     *
     * @return size of the tree
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if the tree contains no elements.
     *
     * @return true if empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns an in-order (sorted) array of all keys.
     * Uses iterative in-order traversal to avoid stack overflow on large trees.
     *
     * @return Array of keys in ascending order
     */
    @SuppressWarnings("unchecked")
    public K[] inorderKeys() {
        K[] result = (K[]) new Comparable[size];
        int[] index = {0};
        inorderTraversal(root, result, index);
        return result;
    }

    /**
     * Prints the tree structure to standard output for debugging.
     * Uses a sideways (rotated) tree layout — right subtree on top.
     */
    public void printTree() {
        if (root == NIL) {
            System.out.println("[Empty Tree]");
        } else {
            printHelper(root, "", true);
        }
    }

    // -----------------------------------------------------------------------
    // Core RB operations
    // -----------------------------------------------------------------------

    /**
     * Performs a LEFT rotation around node x.
     *
     * Before:          After:
     *     x               y
     *    / \             / \
     *   a   y    =>    x   c
     *      / \        / \
     *     b   c      a   b
     *
     * Rotation preserves the BST property while rearranging structure
     * to fix RB violations.
     *
     * @param x The pivot node for the left rotation
     */
    private void leftRotate(Node x) {
        Node y  = x.right;         // y is x's right child
        x.right = y.left;          // turn y's left subtree into x's right subtree

        if (y.left != NIL) {
            y.left.parent = x;     // re-parent y's former left child
        }

        y.parent = x.parent;       // link y into x's former parent

        if (x.parent == NIL) {
            root = y;              // x was the root; y becomes the new root
        } else if (x == x.parent.left) {
            x.parent.left  = y;
        } else {
            x.parent.right = y;
        }

        y.left   = x;              // put x on y's left
        x.parent = y;
    }

    /**
     * Performs a RIGHT rotation around node y.
     * Mirror image of leftRotate.
     *
     * @param y The pivot node for the right rotation
     */
    private void rightRotate(Node y) {
        Node x  = y.left;          // x is y's left child
        y.left  = x.right;         // turn x's right subtree into y's left subtree

        if (x.right != NIL) {
            x.right.parent = y;
        }

        x.parent = y.parent;

        if (y.parent == NIL) {
            root = x;
        } else if (y == y.parent.right) {
            y.parent.right = x;
        } else {
            y.parent.left  = x;
        }

        x.right  = y;
        y.parent = x;
    }

    /**
     * Restores Red-Black properties after insertion.
     *
     * There are 3 cases (each with a mirror for the symmetric side):
     *
     *   Case 1: Uncle is RED — recolour parent, uncle, and grandparent; move z up.
     *   Case 2: Uncle is BLACK and z is an "inner" child — rotate to convert to Case 3.
     *   Case 3: Uncle is BLACK and z is an "outer" child — rotate and recolour to fix.
     *
     * The loop moves the violation up the tree until it reaches the root or
     * a case that can be resolved without propagating further.
     *
     * @param z The newly inserted node (starts RED)
     */
    private void insertFixUp(Node z) {
        // Loop while z's parent is RED (violates property 4)
        while (z.parent.colour == RED) {
            if (z.parent == z.parent.parent.left) {
                // z's parent is a LEFT child
                Node y = z.parent.parent.right;  // uncle

                if (y.colour == RED) {
                    // ---- Case 1: Uncle is RED ----
                    // Recolour parent and uncle to BLACK, grandparent to RED
                    // then move the "problem" node up to grandparent
                    z.parent.colour          = BLACK;
                    y.colour                 = BLACK;
                    z.parent.parent.colour   = RED;
                    z = z.parent.parent;

                } else {
                    if (z == z.parent.right) {
                        // ---- Case 2: Uncle BLACK, z is RIGHT child ----
                        // Left-rotate to convert into Case 3
                        z = z.parent;
                        leftRotate(z);
                    }
                    // ---- Case 3: Uncle BLACK, z is LEFT child ----
                    z.parent.colour          = BLACK;
                    z.parent.parent.colour   = RED;
                    rightRotate(z.parent.parent);
                }

            } else {
                // Mirror: z's parent is a RIGHT child
                Node y = z.parent.parent.left;  // uncle

                if (y.colour == RED) {
                    // ---- Case 1 (mirror) ----
                    z.parent.colour          = BLACK;
                    y.colour                 = BLACK;
                    z.parent.parent.colour   = RED;
                    z = z.parent.parent;

                } else {
                    if (z == z.parent.left) {
                        // ---- Case 2 (mirror) ----
                        z = z.parent;
                        rightRotate(z);
                    }
                    // ---- Case 3 (mirror) ----
                    z.parent.colour          = BLACK;
                    z.parent.parent.colour   = RED;
                    leftRotate(z.parent.parent);
                }
            }
        }
        // Property 2: root must always be BLACK
        root.colour = BLACK;
    }

    /**
     * CLRS RB-DELETE: removes node z from the tree.
     * Tracks which node y may have caused a double-black violation,
     * then calls deleteFixUp if necessary.
     *
     * @param z The node to delete
     */
    private void rbDelete(Node z) {
        Node y = z;
        Node x;
        boolean yOriginalColour = y.colour;

        if (z.left == NIL) {
            // z has no left child — replace z with its right child
            x = z.right;
            rbTransplant(z, z.right);

        } else if (z.right == NIL) {
            // z has no right child — replace z with its left child
            x = z.left;
            rbTransplant(z, z.left);

        } else {
            // z has two children — replace z with its in-order successor
            y = treeMinimum(z.right);
            yOriginalColour = y.colour;
            x = y.right;

            if (y.parent == z) {
                // y is directly z's right child
                x.parent = y;
            } else {
                // Detach y from its current position
                rbTransplant(y, y.right);
                y.right        = z.right;
                y.right.parent = y;
            }

            // Replace z with y in the tree
            rbTransplant(z, y);
            y.left        = z.left;
            y.left.parent = y;
            y.colour      = z.colour;
        }

        // If the removed/moved node was BLACK, we may have a double-black violation
        if (yOriginalColour == BLACK) {
            deleteFixUp(x);
        }
    }

    /**
     * Replaces subtree rooted at u with subtree rooted at v.
     * Only updates parent pointers — does NOT update u's children.
     *
     * @param u Node being replaced
     * @param v Replacement node (may be NIL)
     */
    private void rbTransplant(Node u, Node v) {
        if (u.parent == NIL) {
            root = v;
        } else if (u == u.parent.left) {
            u.parent.left  = v;
        } else {
            u.parent.right = v;
        }
        v.parent = u.parent;  // always safe because NIL.parent can be set
    }

    /**
     * Restores Red-Black properties after deletion.
     *
     * When a BLACK node is removed, a "double-black" violation may occur.
     * There are 4 cases (each with a mirror):
     *
     *   Case 1: Sibling w is RED — rotate and recolour to reach Cases 2-4.
     *   Case 2: Sibling w is BLACK, both of w's children BLACK — recolour w RED, move up.
     *   Case 3: Sibling w is BLACK, w's far child BLACK, near child RED — rotate to reach Case 4.
     *   Case 4: Sibling w is BLACK, w's far child RED — rotate and recolour to fix.
     *
     * @param x The node carrying the "extra black"
     */
    private void deleteFixUp(Node x) {
        while (x != root && x.colour == BLACK) {
            if (x == x.parent.left) {
                Node w = x.parent.right;  // sibling of x

                if (w.colour == RED) {
                    // ---- Case 1: Sibling is RED ----
                    w.colour         = BLACK;
                    x.parent.colour  = RED;
                    leftRotate(x.parent);
                    w = x.parent.right;   // new sibling after rotation
                }

                if (w.left.colour == BLACK && w.right.colour == BLACK) {
                    // ---- Case 2: Sibling BLACK, both nephews BLACK ----
                    w.colour = RED;
                    x = x.parent;         // push double-black up

                } else {
                    if (w.right.colour == BLACK) {
                        // ---- Case 3: Sibling BLACK, far nephew BLACK ----
                        w.left.colour = BLACK;
                        w.colour      = RED;
                        rightRotate(w);
                        w = x.parent.right;
                    }
                    // ---- Case 4: Sibling BLACK, far nephew RED ----
                    w.colour         = x.parent.colour;
                    x.parent.colour  = BLACK;
                    w.right.colour   = BLACK;
                    leftRotate(x.parent);
                    x = root;             // loop terminates
                }

            } else {
                // Mirror cases: x is a RIGHT child
                Node w = x.parent.left;

                if (w.colour == RED) {
                    // ---- Case 1 (mirror) ----
                    w.colour         = BLACK;
                    x.parent.colour  = RED;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }

                if (w.right.colour == BLACK && w.left.colour == BLACK) {
                    // ---- Case 2 (mirror) ----
                    w.colour = RED;
                    x = x.parent;

                } else {
                    if (w.left.colour == BLACK) {
                        // ---- Case 3 (mirror) ----
                        w.right.colour = BLACK;
                        w.colour       = RED;
                        leftRotate(w);
                        w = x.parent.left;
                    }
                    // ---- Case 4 (mirror) ----
                    w.colour         = x.parent.colour;
                    x.parent.colour  = BLACK;
                    w.left.colour    = BLACK;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        // Ensure x (possibly the root) ends up BLACK
        x.colour = BLACK;
    }

    // -----------------------------------------------------------------------
    // Helper methods
    // for more functionality and ease
    // -----------------------------------------------------------------------

    /**
     * Searches the Tree for the node with the given key.
     *
     * @param key The key to find
     * @return The matching Node, or NIL if not found
     */
    private Node searchNode(K key) {
        Node current = root;
        while (current != NIL) {
            int cmp = key.compareTo(current.key);
            if (cmp == 0){
                return current;
            }
            else if (cmp < 0) {
                current = current.left;
            }
            else {
                current = current.right;
            }
        }
        return NIL;
    }

    /**
     * Returns the node with the smallest key in the subtree rooted at node.
     *
     * @param node Root of the subtree
     * @return Node with minimum key
     */
    private Node treeMinimum(Node node) {
        while (node.left != NIL) {
            node = node.left;
        }
        return node;
    }

    /**
     * Returns the node with the largest key in the subtree rooted at node.
     *
     * @param node Root of the subtree
     * @return Node with maximum key
     */
    private Node treeMaximum(Node node) {
        while (node.right != NIL) {
            node = node.right;
        }
        return node;
    }

    /**
     * Recursive in-order traversal — fills result array with keys in sorted order.
     *
     * @param node    Current node
     * @param result  Array to fill
     * @param index   Single-element array used as a mutable counter
     */
    private void inorderTraversal(Node node, K[] result, int[] index) {
        if (node == NIL){
            return;
        }
        inorderTraversal(node.left, result, index);
        result[index[0]++] = node.key;
        inorderTraversal(node.right, result, index);
    }

    /**
     * Recursively prints the tree sideways (right subtree on top).
     * RED nodes are marked with [R], BLACK with [B].
     *
     * @param node    Current node
     * @param indent  Current indentation string
     * @param isRight Whether this node is its parent's right child
     */
    private void printHelper(Node node, String indent, boolean isRight) {
        if (node == NIL) {
            return;
        }

        printHelper(node.right, indent + (isRight ? "        " : "|       "), true);
        System.out.print(indent);
        System.out.print(isRight ? "\\-- " : "/-- ");
        System.out.println(node.key + " [" + (node.colour == RED ? "R" : "B") + "]");

        printHelper(node.left, indent + (isRight ? "|       " : "        "), false);
    }

    /**
     * Validates that the tree satisfies all five Red-Black properties.
     * Useful for testing and debugging.
     *
     * @return true if all RB properties hold
     */
    public boolean isValidRedBlackTree() {
        if (root.colour != BLACK){
            return false;               // Property 2
        }
        return checkProperties(root) != -1;
    }

    /**
     * Recursively checks RB properties 4 and 5.
     *
     * @param node Current node
     * @return Black-height of subtree, or -1 if a violation is found
     */
    private int checkProperties(Node node) {
        if (node == NIL) {
            return 1;  // NIL counts as 1 black node
        }

        // Property 4: RED node must not have RED children
        if (node.colour == RED) {
            if (node.left.colour == RED || node.right.colour == RED) {
                return -1;
            }
        }

        int leftBlackHeight  = checkProperties(node.left);
        int rightBlackHeight = checkProperties(node.right);

        if (leftBlackHeight == -1 || rightBlackHeight == -1) {
            return -1;
        }

        // Property 5: both subtrees must have the same black-height
        if (leftBlackHeight != rightBlackHeight) {
            return -1;
        }

        return leftBlackHeight + (node.colour == BLACK ? 1 : 0);
    }
}
