import java.util.List;

public class BINARY_TREE_INORDER {
    static List<Integer> list;
    public static void main(String[] args) {
        TreeNode tree = new TreeNode(1);
        tree.left = new TreeNode(2);
        tree.right = new TreeNode(3);
        tree.left.left = new TreeNode(4);
        tree.left.right = new TreeNode(5);
        tree.right.left = new TreeNode(6);
        tree.right.right = new TreeNode(7);
    }

    static void inorderTraversal(TreeNode treeNode) {
        if (treeNode == null) {
            return;
        }
        inorderTraversal(treeNode.left);
        list.add(treeNode.data);
        inorderTraversal(treeNode.right);
    }
}


class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
    }
}