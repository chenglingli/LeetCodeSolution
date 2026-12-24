import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class L1992_Find_All_Groups_of_Farmland {


    /*
    You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a 1 represents a hectare of farmland.

    To keep the land organized, there are designated rectangular areas of hectares that consist entirely of farmland.
    These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one group is not four-directionally adjacent to another farmland in a different group.

    land can be represented by a coordinate system where the top left corner of land is (0, 0) and the bottom right corner of land is (m-1, n-1).
    Find the coordinates of the top left and bottom right corner of each group of farmland. A group of farmland with a top left corner at (r1, c1)
        and a bottom right corner at (r2, c2) is represented by the 4-length array [r1, c1, r2, c2].

    Return a 2D array containing the 4-length arrays described above for each group of farmland in land. If there are no groups of farmland, return an empty array.
    You may return the answer in any order.



    Example 1:


    Input: land = [[1,0,0],[0,1,1],[0,1,1]]
    Output: [[0,0,0,0],[1,1,2,2]]
    Explanation:
    The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
    The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
    Example 2:


    Input: land = [[1,1],[1,1]]
    Output: [[0,0,1,1]]
    Explanation:
    The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
    Example 3:


    Input: land = [[0]]
    Output: []
    Explanation:
    There are no groups of farmland.


    Constraints:

    m == land.length
    n == land[i].length
    1 <= m, n <= 300
    land consists of only 0's and 1's.
    Groups of farmland are rectangular in shape.

     */
    public int[][] findFarmland(int[][] land) {
        /*

        题意：
        给你一个二维数组，里面是0和1组成的矩阵。
        0代表森林，1代表耕地。
        耕地是矩形区域，没有相邻的耕地。
        找出所有耕地区域的左上角和右下角坐标，并以二维数组的形式返回。


        思路：
        以左上角为目标点，进行扫描。

        遍历二维数组，如果遇到1，就从这个位置开始向右扩展，直到遇到0
        然后再向下扩展，直到遇到0，得到一个答案
        然后在右边继续扩展。

        然后再看第二行。

        如果某个元素访问过，则记录访问过。

         */

        int m = land.length;
        int n = land[0].length;

        List<int[]> res = new ArrayList<>();
        int[][] visited = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && visited[i][j] != 1) {

                    visited[i][j] = 1;

                    // 从当前位置开始向右扩展，直到遇到0
                    int right = j;
                    while (right < n && land[i][right] == 1) {
                        right++;
                    }

                    // 再向下扩展，直到遇到0
                    int down = i;
                    while (down < m && land[down][j] == 1) {
                        down++;
                    }

                    res.add(new int[]{i, j, down - 1, right - 1});
                    for (int x = i; x < down; x++) {
                        for (int y = j; y < right; y++) {
                            visited[x][y] = 1;
                        }
                    }
                }
            }
        }

        return res.toArray(new int[0][]);
    }

    public int[][] findFarmland2(int[][] land) {
        int rows = land.length, cols = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 1) {  // the top left corner of a new field
                    int r2 = r, c2 = c;
                    for (; r2 < rows && land[r2][c] == 1; r2++) {
                        for (c2 = c; c2 < cols && land[r2][c2] == 1; c2++) {
                            land[r2][c2] = 0;
                        }
                    }
                    ans.add(new int[]{r, c, r2 - 1, c2 - 1});
                }
            }
        }

        return ans.toArray(new int[0][]);
    }

    public static void main(String[] args) {

        L1992_Find_All_Groups_of_Farmland s = new L1992_Find_All_Groups_of_Farmland();
        long sysDate1 = System.currentTimeMillis();

        int[][] land = {{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};

        int[][] res = s.findFarmland(land);
        System.out.println(Arrays.deepToString(res));

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}