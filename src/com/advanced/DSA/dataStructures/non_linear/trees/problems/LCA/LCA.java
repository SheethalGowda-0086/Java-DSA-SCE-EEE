package com.advanced.DSA.dataStructures.non_linear.trees.problems.LCA;

public class LCA {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    static Node LowestCommonAncestor(Node root, int p, int q) {
        if (root == null) {
            return null;   // no LCA for empty tree ( Rule-1a )
        }
        if (root.data == p || root.data == q) {
            return root;  // Rule-1b
        }
        Node left = LowestCommonAncestor(root.left,p,q);
        Node right = LowestCommonAncestor(root.right,p,q);
        if (left != null && right != null) {
            return root;  // Rule-2
        }
        return (left != null ? left : right);  // Rule-3 -> non-null child
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        Node Lca = LowestCommonAncestor(root,1,3);
        System.out.println("LCA: "+Lca.data);
    }
}
