public class L3195_Find_the_Minimum_Area_to_Cover_All_Ones_I {

    /*

    You are given a 2D binary array grid. Find a rectangle with horizontal and vertical sides with the smallest area,
    such that all the 1's in grid lie inside this rectangle.

    Return the minimum possible area of the rectangle.



    Example 1:

    Input: grid = [[0,1,0],[1,0,1]]

    Output: 6

    Explanation:



    The smallest rectangle has a height of 2 and a width of 3, so it has an area of 2 * 3 = 6.

    Example 2:

    Input: grid = [[1,0],[0,0]]

    Output: 1

    Explanation:



    The smallest rectangle has both height and width 1, so its area is 1 * 1 = 1.



    Constraints:

    1 <= grid.length, grid[i].length <= 1000
    grid[i][j] is either 0 or 1.
    The input is generated such that there is at least one 1 in grid.

     */
    public int minimumArea(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int top = m - 1, bottom = 0, left = n - 1, right = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    top = Math.min(top, i);
                    bottom = Math.max(bottom, i);
                    left = Math.min(left, j);
                    right = Math.max(right, j);
                }
            }
        }

        return (bottom - top + 1) * (right - left + 1);
    }


    public int minimumArea2(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int r1 = 0;

        // 寻找从上往下，行上第一个1的位置，即最小的行号
        while (r1 < rows) {
            boolean zero = true;
            for (int i = 0; i < cols; i++) {
                if (grid[r1][i] == 1) {
                    zero = false;
                    break;
                }
            }

            if (zero == false) {
                break;
            }

            r1++;
        }

        // 寻找从下往上，行上第一个1的位置，即最大的行号
        int r2 = rows - 1;
        while (r2 >= r1) {
            boolean zero = true;
            for (int i = 0; i < cols; i++) {
                if (grid[r2][i] == 1) {
                    zero = false;
                    break;
                }
            }

            if (zero == false) {
                break;
            }

            r2--;
        }

        // 寻找从左往右，列上第一个1的位置，即最小的列号
        int c1 = 0;
        while (c1 < cols) {
            boolean zero = true;
            for (int i = 0; i < rows; i++) {
                if (grid[i][c1] == 1) {
                    zero = false;
                    break;
                }
            }

            if (zero == false) {
                break;
            }

            c1++;
        }

        // 寻找从右往左，列上第一个1的位置，即最大的列号
        int c2 = cols - 1;
        while (c2 >= c1) {
            boolean zero = true;
            for (int i = 0; i < rows; i++) {
                if (grid[i][c2] == 1) {
                    zero = false;
                    break;
                }
            }

            if (zero == false) {
                break;
            }

            c2--;
        }

        // 计算最小矩形面积
        return (r2 - r1 + 1) * (c2 - c1 + 1);
    }

    public static void main(String[] args) {

        L3195_Find_the_Minimum_Area_to_Cover_All_Ones_I s = new L3195_Find_the_Minimum_Area_to_Cover_All_Ones_I();
        long sysDate1 = System.currentTimeMillis();

        int[][] grid = {{0, 1, 0}, {1, 0, 1}};
        int res = s.minimumArea(grid);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}