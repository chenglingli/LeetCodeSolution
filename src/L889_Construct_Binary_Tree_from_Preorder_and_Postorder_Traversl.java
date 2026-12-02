import struct.TreeNode;

import java.util.Arrays;

public class L889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversl {

    /*

    Given two integer arrays, preorder and postorder where preorder is the preorder traversal
    of a binary tree of distinct values and postorder is the postorder traversal of the same tree,
    reconstruct and return the binary tree.

    If there exist multiple answers, you can return any of them.

    Example 1:
    Input: preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
    Output: [1,2,3,4,5,6,7]

    Example 2:
    Input: preorder = [1], postorder = [1]
    Output: [1]
    Constraints:

    1 <= preorder.length <= 30
    1 <= preorder[i] <= preorder.length
    All the values of preorder are unique.
    postorder.length == preorder.length
    1 <= postorder[i] <= postorder.length
    All the values of postorder are unique.
    It is guaranteed that preorder and postorder are the preorder traversal and postorder traversal of the same binary tree.

     */
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        /*

        题意：
        基于前序遍历和后续遍历，构建二叉树

         思路：
         1，前序遍历的第一个元素是根节点，后续遍历的最后一个元素也是根节点
         2，需要 两个数组中哪些元素属于左边，哪些元素属于右边


         */

        if (preorder == null || preorder.length == 0) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[0]);
        if (preorder.length == 1) {
            return root;
        }

        int n = preorder.length;
        int i = 1;
        while (i < n && preorder[i] != postorder[n - 2]) {
            i++;
        }

        root.left = constructFromPrePost(Arrays.copyOfRange(preorder, 1, i), Arrays.copyOfRange(postorder, 0, i - 1));
        root.right = constructFromPrePost(Arrays.copyOfRange(preorder, i, n), Arrays.copyOfRange(postorder, i - 1, n - 1));

        return root;
    }

    public static void main(String[] args) {

        L889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversl s = new L889_Construct_Binary_Tree_from_Preorder_and_Postorder_Traversl();

        long sysDate1 = System.currentTimeMillis();

        int[] preorder = {1, 2, 4, 5, 3, 6, 7};
        int[] postorder = {4, 5, 2, 6, 7, 3, 1};
        TreeNode res = s.constructFromPrePost(preorder, postorder);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}