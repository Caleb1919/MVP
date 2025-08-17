package core;

/**
 * Enhanced BST with remove functionality
 */
public class BinarySearchTree<T extends Comparable<T>> {
    protected class Node {
        T data;
        Node left, right;
        
        Node(T data) {
            this.data = data;
        }
    }
    
    protected Node root;
    private int size;

    public void insert(T value) {
        root = insertRec(root, value);
        size++;
    }
    
    private Node insertRec(Node root, T value) {
        if (root == null) {
            return new Node(value);
        }
        
        if (value.compareTo(root.data) < 0) {
            root.left = insertRec(root.left, value);
        } else if (value.compareTo(root.data) > 0) {
            root.right = insertRec(root.right, value);
        }
        
        return root;
    }

    public boolean remove(T value) {
        int initialSize = size;
        root = removeRec(root, value);
        return size != initialSize;
    }
    
    private Node removeRec(Node root, T value) {
        if (root == null) return null;
        
        int cmp = value.compareTo(root.data);
        if (cmp < 0) {
            root.left = removeRec(root.left, value);
        } else if (cmp > 0) {
            root.right = removeRec(root.right, value);
        } else {
            // Node to delete found
            size--;
            // Case 1: No child or one child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            
            // Case 2: Two children
            root.data = minValue(root.right);
            root.right = removeRec(root.right, root.data);
        }
        return root;
    }
    
    private T minValue(Node root) {
        T min = root.data;
        while (root.left != null) {
            min = root.left.data;
            root = root.left;
        }
        return min;
    }

    public CustomList<T> inOrderTraversal() {
        CustomList<T> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }
    
    private void inOrder(Node node, CustomList<T> result) {
        if (node != null) {
            inOrder(node.left, result);
            result.add(node.data);
            inOrder(node.right, result);
        }
    }

    public Node getRoot() {
        return root;
    }

    public boolean contains(T value) {
        return containsRec(root, value);
    }
    
    private boolean containsRec(Node root, T value) {
        if (root == null) return false;
        if (value.equals(root.data)) return true;
        
        return value.compareTo(root.data) < 0 
            ? containsRec(root.left, value) 
            : containsRec(root.right, value);
    }

    public int size() {
        return size;
    }
}