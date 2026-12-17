import java.util.Arrays;

public class L1043_Partition_Array_for_Maximum_Sum {

    /*

    Given an integer array arr, partition the array into (contiguous) subarrays of length at most k.
    After partitioning, each subarray has their values changed to become the maximum value of that subarray.

    Return the largest sum of the given array after partitioning. Test cases are generated so that the answer fits in a 32-bit integer.



    Example 1:
    Input: arr = [1,15,7,9,2,5,10], k = 3
    Output: 84
    Explanation: arr becomes [15,15,15,9,10,10,10]

    Example 2:
    Input: arr = [1,4,1,5,7,3,6,1,9,9,3], k = 4
    Output: 83

    Example 3:
    Input: arr = [1], k = 1
    Output: 1


    Constraints:
    1 <= arr.length <= 500
    0 <= arr[i] <= 10^9
    1 <= k <= arr.length

     */
    public int maxSumAfterPartitioning(int[] arr, int k) {
        /*
        题意：
        给定一个数组，拆成多个最大长度为k子串
        拆后，子串中元素值变为这个子串中的最大值

        期望最后所有元素和保持最大。

        解题思路：
        动态规划 + 滑动窗口

        dp[i] 表示前 i 个元素（arr[0..i-1]）切完后能得到的最大和。dp[0] = 0。

        dp[i] = max( dp[i-len] + maxVal * len )    其中 len = 1 .. min(k, i)


         */

        int n = arr.length;
        int[] dp = new int[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            int maxVal = 0;
            int ans = Integer.MIN_VALUE;

            for (int len = 1; len <= Math.min(k, i); len++) {
                maxVal = Math.max(maxVal, arr[i - len]);
                ans = Math.max(ans, dp[i - len] + maxVal * len);
            }

            dp[i] = ans;
        }

        return dp[n];
    }

    void getMax(int[] arr, int i, int k, int[] dp) {

        if (i >= arr.length) return;
        if (dp[i] != -1) return;

        int ans = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        int x = i + k;

        for (int j = i; j < x && j < arr.length; j++) {
            max = Math.max(max, arr[j]);
            ans = Math.max(ans, max * (j - i + 1) + dp[j + 1]);
        }

        dp[i] = ans;
    }

    public int maxSumAfterPartitioning2(int[] arr, int k) {

        int n = arr.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        dp[n] = 0;

        dp[n - 1] = arr[n - 1];

        for (int i = n - 1; i >= 0; i--) {
            getMax(arr, i, k, dp);
        }

        return dp[0];
    }

    public static void main(String[] args) {

        L1043_Partition_Array_for_Maximum_Sum s = new L1043_Partition_Array_for_Maximum_Sum();
        long sysDate1 = System.currentTimeMillis();

        int[] arr = {1, 15, 7, 9, 2, 5, 10};
        int k = 3;

        int res = s.maxSumAfterPartitioning2(arr, k);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}