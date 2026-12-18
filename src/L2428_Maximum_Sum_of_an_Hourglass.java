public class L2428_Maximum_Sum_of_an_Hourglass {

    /*

    You are given an m x n integer matrix grid.

    We define an hourglass as a part of the matrix with the following form:


    Return the maximum sum of the elements of an hourglass.

    Note that an hourglass cannot be rotated and must be entirely contained within the matrix.



    Example 1:


    Input: grid = [[6,2,1,3],[4,2,1,5],[9,2,8,7],[4,1,2,9]]
    Output: 30
    Explanation: The cells shown above represent the hourglass with the maximum sum: 6 + 2 + 1 + 2 + 9 + 2 + 8 = 30.
    Example 2:


    Input: grid = [[1,2,3],[4,5,6],[7,8,9]]
    Output: 35
    Explanation: There is only one hourglass in the matrix, with the sum: 1 + 2 + 3 + 5 + 7 + 8 + 9 = 35.


    Constraints:
    m == grid.length
    n == grid[i].length
    3 <= m, n <= 150
    0 <= grid[i][j] <= 10^6

     */
    public int maxSum(int[][] grid) {
        /*
        题意：
        给定一个数字矩阵，计算最大的太阳镜形状内的和
        太阳镜形状，就是 3*3的矩阵，中间一行的两边值不要

         */

        int m = grid.length;
        int n = grid[0].length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < m - 2; i++) {
            for (int j = 0; j < n - 2; j++) {
                max = Math.max(max, grid[i][j] + grid[i][j + 1] + grid[i][j + 2] + grid[i + 1][j + 1] + grid[i + 2][j] + grid[i + 2][j + 1] + grid[i + 2][j +
                        2]);
            }
        }

        return max;
    }

    public int maxSum2(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        // 当前 3x3 窗口的起始/结束行列
        int srow = 0;
        int erow = 2;
        int scol = 0;
        int ecol = 2;
        int maxSum = Integer.MIN_VALUE;

        // 逐行向下滑动窗口
        while (erow < n) {
            // 当前行内从左到右滑动
            while (ecol < m) {
                int sum = 0;

                // 沙漏上边一行
                for (int i = scol; i <= ecol; i++) {
                    sum += grid[srow][i];
                }
                // 沙漏下边一行
                for (int i = scol; i <= ecol; i++) {
                    sum += grid[erow][i];
                }

                // 沙漏中心格
                sum += grid[srow + 1][scol + 1];
                maxSum = Math.max(maxSum, sum);

                // 窗口右移一列
                scol++;
                ecol++;
            }

            // 窗口下移一行，并重置列范围
            srow++;
            erow++;
            scol = 0;
            ecol = 2;
        }

        return maxSum;
    }

    public static void main(String[] args) {

        L2428_Maximum_Sum_of_an_Hourglass s = new L2428_Maximum_Sum_of_an_Hourglass();
        long sysDate1 = System.currentTimeMillis();

        int[][] grid = {
                {6, 2, 1, 3},
                {4, 2, 1, 5},
                {9, 2, 8, 7},
                {4, 1, 2, 9}
        };

        int res = s.maxSum(grid);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}