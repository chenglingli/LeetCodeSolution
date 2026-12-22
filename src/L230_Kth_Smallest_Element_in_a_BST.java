import struct.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class L230_Kth_Smallest_Element_in_a_BST {

    /*

    Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.

    Example 1:
    Input: root = [3,1,4,null,2], k = 1
    Output: 1

    Example 2:
    Input: root = [5,3,6,2,4,null,null,1], k = 3

    Output: 3
    Constraints:
    The number of nodes in the tree is n.
    1 <= k <= n <= 10^4
    0 <= Node.val <= 10^4


    Follow up: If the BST is modified often
    (i.e., we can do insert and delete operations) and you need to find the kth smallest frequently,
    how would you optimize?

     */

    int res = 0;
    int count = 0;

    public int kthSmallest(TreeNode root, int k) {

        /*
        题意：
        给定一颗二叉搜索树，和一个整数k，返回树中第k小的值（1索引）。

        解法：
        1. 利用二叉搜索树的性质，前序遍历会得到一个递增的数组，直接返回第k个元素即可

         */

        preOrder(root, k);
        return res;
    }

    void preOrder(TreeNode root, int k) {

        if (root == null) {
            return;
        }

        if (count > k) {
            return;
        }

        preOrder(root.left, k);
        count++;
        if (count == k) {
            res = root.val;
            return;
        }
        preOrder(root.right, k);
    }

    public int kthSmallest2(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        preOrder2(root, list);
        return list.get(k - 1);

    }

    public void preOrder2(TreeNode root, List<Integer> list) {
        if (root == null)
            return;
        preOrder2(root.left, list);
        list.add(root.val);
        preOrder2(root.right, list);
    }


    public static void main(String[] args) {
        L230_Kth_Smallest_Element_in_a_BST s = new L230_Kth_Smallest_Element_in_a_BST();
        long sysDate1 = System.currentTimeMillis();

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);

        int k = 2;

        int res = s.kthSmallest(root, k);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}