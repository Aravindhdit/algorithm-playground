package com.algorithms.tree;

/**
 * Implementation of a Binary Search Tree (BST).
 * 
 * A BST is a binary tree where:
 * - Left subtree contains only nodes with keys less than parent's key
 * - Right subtree contains only nodes with keys greater than parent's key
 * - Both left and right subtrees are also BSTs
 * 
 * Time Complexity:
 * - Average: O(log n) for search, insert, delete
 * - Worst: O(n) when tree becomes skewed
 * 
 * Space Complexity: O(h) where h is height, due to recursion
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class BinarySearchTree {
    
    private Node root;
    
    /**
     * Node class representing each element in the BST.
     */
    private static class Node {
        int data;
        Node left;
        Node right;
        
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    /**
     * Inserts a value into the BST.
     * 
     * @param value value to insert
     */
    public void insert(int value) {
        root = insertRecursive(root, value);
    }
    
    private Node insertRecursive(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        
        if (value < node.data) {
            node.left = insertRecursive(node.left, value);
        } else if (value > node.data) {
            node.right = insertRecursive(node.right, value);
        }
        
        return node;
    }
    
    /**
     * Searches for a value in the BST.
     * 
     * @param value value to search
     * @return true if found, false otherwise
     */
    public boolean search(int value) {
        return searchRecursive(root, value);
    }
    
    private boolean searchRecursive(Node node, int value) {
        if (node == null) {
            return false;
        }
        
        if (value == node.data) {
            return true;
        }
        
        if (value < node.data) {
            return searchRecursive(node.left, value);
        } else {
            return searchRecursive(node.right, value);
        }
    }
    
    /**
     * Deletes a value from the BST.
     * 
     * @param value value to delete
     */
    public void delete(int value) {
        root = deleteRecursive(root, value);
    }
    
    private Node deleteRecursive(Node node, int value) {
        if (node == null) {
            return null;
        }
        
        if (value < node.data) {
            node.left = deleteRecursive(node.left, value);
        } else if (value > node.data) {
            node.right = deleteRecursive(node.right, value);
        } else {
            // Node with only one child or no child
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }
            
            // Node with two children: Get inorder successor
            node.data = minValue(node.right);
            node.right = deleteRecursive(node.right, node.data);
        }
        
        return node;
    }
    
    private int minValue(Node node) {
        int minValue = node.data;
        while (node.left != null) {
            minValue = node.left.data;
            node = node.left;
        }
        return minValue;
    }
    
    /**
     * Performs inorder traversal (Left-Root-Right).
     * Prints elements in sorted order.
     */
    public void inorderTraversal() {
        inorderRecursive(root);
    }
    
    private void inorderRecursive(Node node) {
        if (node != null) {
            inorderRecursive(node.left);
            System.out.print(node.data + " ");
            inorderRecursive(node.right);
        }
    }
    
    /**
     * Performs preorder traversal (Root-Left-Right).
     */
    public void preorderTraversal() {
        preorderRecursive(root);
    }
    
    private void preorderRecursive(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorderRecursive(node.left);
            preorderRecursive(node.right);
        }
    }
    
    /**
     * Performs postorder traversal (Left-Right-Root).
     */
    public void postorderTraversal() {
        postorderRecursive(root);
    }
    
    private void postorderRecursive(Node node) {
        if (node != null) {
            postorderRecursive(node.left);
            postorderRecursive(node.right);
            System.out.print(node.data + " ");
        }
    }
    
    /**
     * Finds the minimum value in the tree.
     * 
     * @return minimum value
     */
    public int findMin() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        return minValue(root);
    }
    
    /**
     * Finds the maximum value in the tree.
     * 
     * @return maximum value
     */
    public int findMax() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }
    
    /**
     * Calculates the height of the tree.
     * 
     * @return height of tree
     */
    public int height() {
        return heightRecursive(root);
    }
    
    private int heightRecursive(Node node) {
        if (node == null) {
            return -1;
        }
        
        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    /**
     * Counts the number of nodes in the tree.
     * 
     * @return number of nodes
     */
    public int size() {
        return sizeRecursive(root);
    }
    
    private int sizeRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + sizeRecursive(node.left) + sizeRecursive(node.right);
    }
}
