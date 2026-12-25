public class L959_Regions_Cut_By_Slashes {

    /*
    An n x n grid is composed of 1 x 1 squares where each 1 x 1 square consists of a '/', '\', or blank space ' '.
    These characters divide the square into contiguous regions.

    Given the grid grid represented as a string array, return the number of regions.

    Note that backslash characters are escaped, so a '\' is represented as '\\'.



    Example 1:
    Input: grid = [" /","/ "]
    Output: 2

    Example 2:
    Input: grid = [" /","  "]
    Output: 1

    Example 3:
    Input: grid = ["/\\","\\/"]
    Output: 5
    Explanation: Recall that because \ characters are escaped, "\\/" refers to \/, and "/\\" refers to /\.


    Constraints:

    n == grid.length == grid[i].length
    1 <= n <= 30
    grid[i][j] is either '/', '\', or ' '.

     */

    public int regionsBySlashes(String[] grid) {

        /*
        题意：
        给定一个字符数组，每个字符可以是'/'、'\'或者空格。
        这个字符数组有n行，每行有n个字符，构成一个正方形

        需要计算，按照这个字符数组构成的图形，被分成几块区域

        思路：
        将图放大3倍
        每个'/'、'\'都变成一个3x3的正方形
        空格变成一个3x3的空格

        然后遍历这个3倍大的图，遇到0就进行dfs，将这个0所在的区域标记为1
        最后统计1的个数，就是答案

         */
        int n = grid.length;
        int[][] g = new int[n * 3][n * 3];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                char ch = grid[r].charAt(c);
                if (ch == '/') {
                    g[3 * r][3 * c + 2] = 1;
                    g[3 * r + 1][3 * c + 1] = 1;
                    g[3 * r + 2][3 * c] = 1;
                } else if (ch == '\\') {
                    g[3 * r][3 * c] = 1;
                    g[3 * r + 1][3 * c + 1] = 1;
                    g[3 * r + 2][3 * c + 2] = 1;
                }
            }
        }
        int regions = 0;
        for (int i = 0; i < n * 3; i++) {
            for (int j = 0; j < n * 3; j++) {
                if (g[i][j] == 0) {
                    dfs(g, i, j);
                    regions++;
                }
            }
        }
        return regions;
    }

    void dfs(int[][] g, int i, int j) {
        int n = g.length;
        if (i < 0 || i >= n || j < 0 || j >= n || g[i][j] != 0) return;
        g[i][j] = 1;
        dfs(g, i - 1, j);
        dfs(g, i + 1, j);
        dfs(g, i, j - 1);
        dfs(g, i, j + 1);
    }

    public static void main(String[] args) {

        L959_Regions_Cut_By_Slashes s = new L959_Regions_Cut_By_Slashes();

        long sysDate1 = System.currentTimeMillis();

        String[] grid = {" /", "/ "};
        int res = s.regionsBySlashes(grid);

        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}