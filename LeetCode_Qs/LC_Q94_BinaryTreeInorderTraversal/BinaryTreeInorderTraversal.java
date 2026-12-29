package LC_Q94_BinaryTreeInorderTraversal;

import java.util.*;

public class BinaryTreeInorderTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
            left = right = null;
        }
    }

    // Inorder Traversal: Left -> Root -> Right
    public static void inorder(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }

        inorder(root.left, ans);

        ans.add(root.val);

        inorder(root.right, ans);
    }

    // Build Binary Tree using user input
    public static TreeNode buildTree(Scanner sc) {

        System.out.print("Enter node value (-1 for NULL): ");
        int val = sc.nextInt();

        if (val == -1) {
            return null;
        }

        TreeNode root = new TreeNode(val);

        System.out.println("Enter left child of " + val);
        root.left = buildTree(sc);

        System.out.println("Enter right child of " + val);
        root.right = buildTree(sc);

        return root;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Create Binary Tree:");
        TreeNode root = buildTree(sc);

        List<Integer> ans = new ArrayList<>();

        inorder(root, ans);

        System.out.println("Inorder Traversal: " + ans);

        sc.close();
    }
}

