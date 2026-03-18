package com.advanced.DSA.dataStructures.non_linear.trees.problems.diameter;

public class Node {
    int data;
    Node left;
    Node right;
    static int diameter = 0;
    Node(int data) {
        this.data=data;
        this.left=this.right=null;
    }
    public static int findHeight(Node root) {
        if (root == null) {
            return 0;       // bcoz the height of an empty tree is 0
        }
        int LeftHeight = findHeight(root.left);
        int RightHeight = findHeight(root.right);
        diameter = Math.max(diameter, LeftHeight+RightHeight);  // exclude
       // diameter = Math.max(diameter, LeftHeight+RightHeight+1);  // include
        return Math.max(LeftHeight, RightHeight) + 1;
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.right = new Node(4);
        root.right.right.right = new Node(5);
        System.out.println("Height: "+findHeight(root));
        System.out.println("Diameter: "+diameter);
    }
}