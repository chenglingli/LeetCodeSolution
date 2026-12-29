import struct.TreeNode;

public class L979_Distribute_Coins_in_Binary_Tree {

    /*

    You are given the root of a binary tree with n nodes where each node in the tree has node.val coins.
    There are n coins in total throughout the whole tree.

    In one move, we may choose two adjacent nodes and move one coin from one node to another.
    A move may be from parent to child, or from child to parent.

    Return the minimum number of moves required to make every node have exactly one coin.

    Example 1:
    Input: root = [3,0,0]
    Output: 2
    Explanation: From the root of the tree, we move one coin to its left child, and one coin to its right child.

    Example 2:
    Input: root = [0,3,0]
    Output: 3
    Explanation: From the left child of the root, we move two coins to the root [taking two moves].
    Then, we move one coin from the root of the tree to the right child.


    Constraints:
    The number of nodes in the tree is n.
    1 <= n <= 100
    0 <= Node.val <= n
    The sum of all Node.val is n.

     */

    int moves = 0;

    public int distributeCoins(TreeNode root) {
        /*
        题意：
        有一颗二叉树，有n个节点
        每个节点上有node.val个硬币
        操作，每次可以把一个硬币挪到相邻节点上

        期望：
        用最少的操作，让每个节点上只有一个硬币

        思路：
        这题的关键是：不要去模拟每次怎么挪硬币，而是算每条边上必须流过多少枚硬币。

        整棵树一共 n 个节点、n 枚硬币，最终每个节点恰好 1 枚，所以一定能分完。硬币只能沿边走，一条边上每过 1 枚硬币，就要花 1 步。

        核心观察
        看任意一个子树。它内部有 nodes 个节点、coins 枚硬币，那么：

        如果 coins > nodes，多出来的硬币必须通过「这个子树连向父节点的那条边」送出去。
        如果 coins < nodes，缺的硬币必须通过同一条边从外面送进来。
        如果刚好相等，这条边上不用过硬币。
        这条边上必须经过的硬币数，就是 |coins - nodes|。不管这些硬币最后要去哪，它们都得先穿过这条边，所以这已经是最少步数里、这条边必须贡献的部分。

         */

        dfs(root);
        return moves;
    }


    int dfs(TreeNode node) {
        if (node == null)
            return 0;
        int left = dfs(node.left);
        int right = dfs(node.right);

        moves += Math.abs(left) + Math.abs(right);
        return node.val + left + right - 1;
    }

    public static void main(String[] args) {

        L979_Distribute_Coins_in_Binary_Tree s = new L979_Distribute_Coins_in_Binary_Tree();

        long sysDate1 = System.currentTimeMillis();

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(0);
        root.right = new TreeNode(0);

        int res = s.distributeCoins(root);

        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}