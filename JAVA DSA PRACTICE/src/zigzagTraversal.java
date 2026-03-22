import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


/*
             9
            / \
           1   3
          /     \
         2       4
* */

public class zigzagTraversal {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.val = 9;
        tree.left = new BinaryTree(1);
        tree.left.left = new BinaryTree(2);
        tree.right = new BinaryTree(3);
        tree.right.right = new BinaryTree(4);

        List<List<Integer>> list = zigzagTraversal(tree);

        System.out.println(list.toString());
    }

    static List<List<Integer>> zigzagTraversal(BinaryTree tree) {
        Queue<BinaryTree> queue = new LinkedList();
        List<List<Integer>> list = new ArrayList<>();
        queue.add(tree);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> innerList = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                BinaryTree tros = queue.poll();

                if (tros != null) {
                    innerList.add(tros.val);
                    if (tros.left != null) {
                        queue.add(tros.left);
                    }
                    if (tros.right != null) {
                        queue.add(tros.right);
                    }
                }
            }
            list.add(innerList);
        }

        return list;
    }
}

class BinaryTree {
    int val;
    BinaryTree left;
    BinaryTree right;

    BinaryTree (int val) {
        this.val = val;
    }
    BinaryTree () {
    }
}
