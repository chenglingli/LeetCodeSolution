import struct.TreeNode;

public class L865_Smallest_Subtree_with_all_the_Deepest_Nodes {

    /*

    Given the root of a binary tree, the depth of each node is the shortest distance to the root.

    Return the smallest subtree such that it contains all the deepest nodes in the original tree.

    A node is called the deepest if it has the largest depth possible among any node in the entire tree.

    The subtree of a node is a tree consisting of that node, plus the set of all descendants of that node.



    Example 1:


    Input: root = [3,5,1,6,2,0,8,null,null,7,4]
    Output: [2,7,4]
    Explanation: We return the node with value 2, colored in yellow in the diagram.
    The nodes coloured in blue are the deepest nodes of the tree.
    Notice that nodes 5, 3 and 2 contain the deepest nodes in the tree but node 2 is the smallest subtree among them, so we return it.
    Example 2:

    Input: root = [1]
    Output: [1]
    Explanation: The root is the deepest node in the tree.
    Example 3:

    Input: root = [0,1,3,null,2]
    Output: [2]
    Explanation: The deepest node in the tree is 2, the valid subtrees are the subtrees of nodes 2, 1 and 0 but the subtree of node 2 is the smallest.


    Constraints:

    The number of nodes in the tree will be in the range [1, 500].
    0 <= Node.val <= 500
    The values of the nodes in the tree are unique.

     */

    private static class Result {
        TreeNode node;
        int depth;
        Result(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        /*
        题意：
        给定一个二叉树，找到包含所有最深节点的最小子树

        思路：
        一次 DFS
    自底向上，每个节点返回两件事：子树高度，以及「这棵子树里、盖住全部最深节点的最小根」。
    左右高度相等：两边都有同样深的节点，当前节点就是分叉点，返回自己。
    一边更高：最深节点全在那一边，把那一边的答案原样往上传，高度加 1。

         */

        Result result = dfs(root);
        return result.node;
    }

    private Result dfs(TreeNode node ) {

        if (node == null) {
            return new Result(null, 0);
        }

        Result left = dfs(node.left);
        Result right = dfs(node.right);

        if (left.depth == right.depth) {
            return new Result(node, left.depth + 1);
        }

        if (left.depth > right.depth) {
            return new Result(left.node, left.depth + 1);
        } else {
            return new Result(right.node, right.depth + 1);
        }
    }


    public static void main(String[] args) {

        L865_Smallest_Subtree_with_all_the_Deepest_Nodes s = new L865_Smallest_Subtree_with_all_the_Deepest_Nodes();
        long sysDate1 = System.currentTimeMillis();

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode res = s.subtreeWithAllDeepest(root);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}