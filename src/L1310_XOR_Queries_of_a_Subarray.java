import java.util.Arrays;

public class L1310_XOR_Queries_of_a_Subarray {


    /*

    You are given an array arr of positive integers. You are also given the array queries where queries[i] = [lefti, righti].

    For each query i compute the XOR of elements from lefti to righti (that is, arr[lefti] XOR arr[lefti + 1] XOR ... XOR arr[righti] ).

    Return an array answer where answer[i] is the answer to the ith query.



    Example 1:

    Input: arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
    Output: [2,7,14,8]
    Explanation:
    The binary representation of the elements in the array are:
    1 = 0001
    3 = 0011
    4 = 0100
    8 = 1000
    The XOR values for queries are:
    [0,1] = 1 xor 3 = 2
    [1,2] = 3 xor 4 = 7
    [0,3] = 1 xor 3 xor 4 xor 8 = 14
    [3,3] = 8

    Example 2:
    Input: arr = [4,8,2,10], queries = [[2,3],[1,3],[0,0],[0,3]]
    Output: [8,0,4,4]


    Constraints:
    1 <= arr.length, queries.length <= 3 * 10^4
    1 <= arr[i] <= 10^9
    queries[i].length == 2
    0 <= lefti <= righti < arr.length
     */

    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            res[i] = xor(arr, queries[i][0], queries[i][1]);
        }
        return res;
    }

    private int xor(int[] arr, int left, int right) {
        int ans = 0;
        for (int i = left; i <= right; i++) {
            ans ^= arr[i];
        }
        return ans;
    }

    /*
    实现思路：
    前缀异或累积值概念
    计算出前i个元素累积异或值

    所以
    xorValue[i] = arr[0]^arr[1]^...^arr[i-1]^arr[i];

    所以，当需要计算 arr[left] ^ arr[left+1] ^ ... ^ arr[right]时，只需要
    xorValue[left-1] ^ xorValue[right]即可;

    为什么呢？
    因为 xorValue[left-1] 就是 arr[0]^arr[1]^...^arr[left-2]^arr[left-1];
    而 xorValue[right] 就是 arr[0]^arr[1]^...^arr[left-1]^arr[left]^...^arr[right];

    a ^ a = 0;
    a ^ 0 = a;
    所以 xorValue[left-1] ^ xorValue[right] 就是
        arr[0]^arr[1]^...^arr[left-2]^arr[left-1]^
        arr[0]^arr[1]^...^arr[left-2]^arr[left-1]^arr[left]...^arr[right] =
        0 ^ 0 ^ 0 ^ arr[left]...^arr[right];
        = arr[left]...^arr[right];
     */
    public int[] xorQueries2(int[] arr, int[][] queries) {

        //Idx-886 //Optimised
        for (int i = 1; i < arr.length; i++) {
            arr[i] ^= arr[i - 1];
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int left = queries[i][0];
            int right = queries[i][1];
            if (left == 0) ans[i] = arr[right];
            else ans[i] = arr[left - 1] ^ arr[right];
        }

        return ans;
    }

    public static void main(String[] args) {

        L1310_XOR_Queries_of_a_Subarray s = new L1310_XOR_Queries_of_a_Subarray();
        long sysDate1 = System.currentTimeMillis();

        int[] arr = {1, 3, 4, 8};
        int[][] queries = {{0, 1}, {1, 2}, {0, 3}, {3, 3}};

        int[] res = s.xorQueries(arr, queries);
        System.out.println(Arrays.toString(res));

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}