package com.advanced.DSA.dataStructures.non_linear.trees.traversals.DFS;

public class Node {
    int data;  // the data of the node
    Node left;  // address of the left child
    Node right;  // address of the right child
    Node(int data) {
        this.data=data;
        this.left=this.right=null;  // node has no children initially
    }
    public static void preOrder(Node root) {  // DLR
        if (root != null) {
            System.out.print(root.data+" "); // Data -> print
            preOrder(root.left);               // Left
            preOrder(root.right);              // Right
        }
    }
    public static void inOrder(Node root) {  // LDR
        if (root != null) {
            inOrder(root.left);                  // Left
            System.out.print(root.data+" ");   // Data -> print
            inOrder(root.right);                 // Right
        }
    }
    public static void postOrder(Node root) {  // LRD
        if (root != null) {
            postOrder(root.left);                // Left
            postOrder(root.right);               // Right
            System.out.print(root.data+" ");   // Data -> print
        }
    }

    public static void main(String[] args) {
        // construct a binary tree
        // we must construct the tree from
        // top to bottom, left to right, level by level
        // level 0
        Node root = new Node(1);
        // level 1
        root.left = new Node(2);
        root.right = new Node(3);
        // level 2
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        // level 3
        root.left.right.left = new Node(9);
        root.right.right.left = new Node(15);
        System.out.println("PreOrder Traversal");
        preOrder(root);
        System.out.println();
        System.out.println("InOrder Traversal");
        inOrder(root);
        System.out.println();
        System.out.println("PostOrder Traversal");
        postOrder(root);
        System.out.println();
    }
}
