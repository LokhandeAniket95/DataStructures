package com.datastructure.BinaryTree;

public class BinaryTreeDs {
	
	public Node root;
	
	BinaryTreeDs() {
        root = null;
    }
	
	void insert(int key) {
        root = insertRec(root, key);
    }

    // A recursive function to insert a new key in a BST
    Node insertRec(Node root, int key) {
        // If the tree is empty, return a new node
        if (root == null) {
            root = new Node(key);
            return root;
        }

        // Otherwise, recur down the tree
        if (key < root.data) {
            root.left = insertRec(root.left, key);
        } else if (key > root.data) {
            root.right = insertRec(root.right, key);
        }

        // return the (unchanged) node pointer
        return root;
    }

    // Method to perform inorder traversal of the tree
    void inorder() {
        inorderRec(root);
    }

    // A utility function to do inorder traversal of the BST
    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

	public static void main(String[] args) {
		BinaryTreeDs tree = new BinaryTreeDs();

        // Insert some nodes
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        // Perform inorder traversal
        System.out.println("Inorder traversal:");
        tree.inorder();
	}

}
